package com.example.NTT_SERVICE_PROVISIONING.Controller;


import com.example.NTT_SERVICE_PROVISIONING.Config.SSHConnection;
import com.example.NTT_SERVICE_PROVISIONING.Config.SSHConnectionTest;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/Service_Provisioning")
public class ExecutionController {



    @GetMapping("/take-backup")
    public ResponseEntity<String> executeSingleCommand(
            @RequestParam String batchId,
            @RequestParam String nodeIp,
            @RequestParam String taskNo) {

        try {
//            System.out.println("enter into script");

            String sshCommand = String.format(
                    "python3.12 -u /home/vegyan/Hrishi/Provisioning_Scripts/take_backup.py \"%s\" %s %s",
                    batchId, nodeIp, taskNo
            );

//            System.out.println("Executing SSH Command: " + sshCommand);

            SSHConnectionTest ssh = new SSHConnectionTest();
            String sshResponse = ssh.initiateRequest(sshCommand, "configpath");

//            System.out.println("SSH Output: " + sshResponse);

            String output = sshResponse.toLowerCase();

            //  FAILED
            if (output.contains("failed")) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("FAILED");
            }

            //  SUCCESS
            if (output.contains("success")) {

                String fileName = batchId + "_" + nodeIp + "_" + taskNo + "_backup_config.txt";

                return ResponseEntity.ok(fileName);
            }

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("UNKNOWN_RESPONSE");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("EXCEPTION");
        }
    }


    @GetMapping("/download-backup")
    public ResponseEntity<String> getBackupFileContent(@RequestParam String fileName) {

        try {
            //  Clean input
            fileName = fileName.trim();

            //  Full path (same folder where backup is stored)
            String filePath = "/home/vegyan/Hrishi/Provisioning_Scripts/CONFIG_BACKUP/" + fileName;

            //  IMPORTANT: wrap in quotes because filename contains ':' and '.'
            String command = "cat \"" + filePath + "\"";

//            System.out.println("Executing command: " + command);

            String result = SSHConnection.execute(command);

            //  Debug
//            System.out.println("Command Output:\n" + result);

            if (result == null || result.trim().isEmpty()) {
                return ResponseEntity.ok("FILE_NOT_FOUND");
            }

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("ERROR_READING_FILE");
        }
    }


    @GetMapping("/execute-template")
    public ResponseEntity<String> executeTemplateScript(
            @RequestParam String ip,
            @RequestParam String fileName) {

        try {

            // Base directory where templates are stored
            String basePath = "/home/vegyan/Hrishi/NTT/template/generated_templates/";

            // Build full file path
            String filePath = basePath + fileName;

            // Build SSH command
            String sshCommand = String.format(
                    "python3.12 -u /home/vegyan/Hrishi/Provisioning_Scripts/template_execution.py %s %s",
                    ip,
                    filePath
            );

//            System.out.println("Executing SSH Command: " + sshCommand);

            SSHConnectionTest ssh = new SSHConnectionTest();
            String sshResponse = ssh.initiateRequest(sshCommand, "configpath");

//            System.out.println("SSH Output: " + sshResponse);

            String output = sshResponse.toLowerCase();

            // FAILED CASE
            if (output.contains("failed") || output.contains("error")) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("FAILED");
            }

            // SUCCESS CASE
            if (output.contains("success")) {
                return ResponseEntity.ok("SUCCESS");
            }

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("UNKNOWN_RESPONSE");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("EXCEPTION");
        }
    }



@GetMapping("/get-executed-template_log")
public ResponseEntity<?> getExecutedTemplate(@RequestParam String fileName) {
    try {
        fileName = fileName.trim();

        String filePath = "/home/vegyan/Hrishi/Provisioning_Scripts/TEMPLATE_EXECUTION/" + fileName;

        //  Read file remotely using SSH
        String command = "cat " + filePath;

        SSHConnectionTest ssh = new SSHConnectionTest();
        String output = ssh.initiateRequest(command, "configpath");

        // Handle file not found case
        if (output == null || output.toLowerCase().contains("no such file")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("File not found");
        }

        return ResponseEntity.ok(output);

    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error reading file");
    }
}

}
