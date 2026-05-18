package com.example.NTT_SERVICE_PROVISIONING.Controller;


import com.example.NTT_SERVICE_PROVISIONING.Config.SSHConnection;
import com.example.NTT_SERVICE_PROVISIONING.Service.TemplateCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;


import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import java.io.IOException;


@RestController
@RequestMapping("/Service_Provisioning")
public class TemplateCreationController {

    private static final String BASE_PATH =
            "/home/vegyan/Hrishi/NTT/template/generated_templates/";


    @Autowired
    private TemplateCreationService templateService;

    @GetMapping("/config")
    public List<Map<String, Object>> getTemplateConfig(
            @RequestParam String solutionType) {

        return templateService.getTemplateConfig(solutionType);
    }

    @GetMapping("/username-From-TaskNo")
    public List<Map<String, Object>> getUsernameFromTaskNo(
            @RequestParam String taskNumber) {
        return templateService.getUsernameFromTaskNo(taskNumber);
    }


    @GetMapping("/username")
    public List<Map<String, Object>> getUsername() {

        return templateService.getUsername();
    }


    @PostMapping("/assignBatchToUser")
    public ResponseEntity<String> assignBatch(
            @RequestParam String batchId,
            @RequestParam String username) {

        templateService.assignBatchToUser(batchId, username);

        return ResponseEntity.ok("Batch assigned successfully");
    }



    @GetMapping("/generate-template")
    public String generateTemplate(
            @RequestParam String taskNo,
            @RequestParam String circuitId,
            @RequestParam String nodeIp) {

        try {
            //  Run Python script and capture output
            String pythonCommand = String.format(
                    "python3.12 /home/vegyan/Hrishi/NTT/template/generate_template_v5.py %s %s %s",
                    taskNo, circuitId, nodeIp
            );

            String rawOutput = SSHConnection.execute(pythonCommand); // capture stdout

            //  Remove unwanted lines
            String[] lines = rawOutput.split("\n");
            StringBuilder cleanedOutput = new StringBuilder();

            for (String line : lines) {
                line = line.trim();
                if (line.equals("=========== GENERATED CONFIG ===========")) continue; // skip header
                if (line.startsWith("Configuration saved to")) continue;       // skip footer
                cleanedOutput.append(line).append("\n");
            }

            return cleanedOutput.toString().trim(); // return cleaned config

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    @PostMapping("/saveconfigfile")
    public ResponseEntity<String> saveConfig(@RequestBody Map<String, String> request) {

        try {

            String ip = request.get("nodeIp");
            String configData = request.get("config");
            String taskNo = request.get("taskNo"); //

//            String fileName = ip.replace(".", "_") + "_config.txt";

            String batchId = request.get("batchId");

            String fileName = batchId + "_" + ip.replace(".", "_") + "_" + taskNo + "_config.txt";

            String remoteDir = "/home/vegyan/Hrishi/NTT/template/generated_templates/";
            String remoteFile = remoteDir + fileName;

            SSHConnection.execute("mkdir -p " + remoteDir);

            String encodedConfig = java.util.Base64
                    .getEncoder()
                    .encodeToString(configData.getBytes());

            String command = "echo " + encodedConfig + " | base64 -d > " + remoteFile;

            SSHConnection.execute(command);

            return ResponseEntity.ok("File saved on remote server: " + remoteFile);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error saving file");
        }
    }


    @PostMapping("/send-template-approval-email")
    public ResponseEntity<String> sendTemplateApproval(
            @RequestBody Map<String, String> request) {

        try {
            String taskRefId = request.get("task_ref_id");
            String taskNumber = request.get("task_number");
            String sendTo = request.get("Send_to");

            if (taskRefId == null || taskNumber == null || sendTo == null) {
                return ResponseEntity.badRequest()
                        .body("Missing required parameters");
            }

            String scriptPath = "/home/vegyan/Hrishi/NTT/Email_scripts/NTT_Config_Mail.py";

            // use python3.12 exactly
            String command = String.format(
                    "python3.12 %s '%s' '%s' '%s'",
                    scriptPath,
                    taskRefId,
                    taskNumber,
                    sendTo
            );

            String output = SSHConnection.execute(command);

//            System.out.println("Python Script Output: " + output);

            return ResponseEntity.ok(
                    "Approval script executed successfully. Output: " + output
            );

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Failed to execute approval script: " + e.getMessage());
        }
    }


}
