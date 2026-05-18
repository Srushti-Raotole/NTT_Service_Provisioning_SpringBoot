package com.example.NTT_SERVICE_PROVISIONING.Controller;


import com.example.NTT_SERVICE_PROVISIONING.Config.SSHConnection;
import com.example.NTT_SERVICE_PROVISIONING.Service.PendingApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.*;

@RestController
@RequestMapping("/Service_Provisioning")
public class PendingApprovalController {
    @Autowired
    private PendingApprovalService service;

    @GetMapping("/PendingRequests_Status_By_Username")
    public List<LinkedHashMap<String, Object>> getOrderDetailsByUsername(
            @RequestParam String username) {

        return service.getPendingRequestsByUsername(username);
    }

    @PostMapping("/updateApprovalStatus")
    public ResponseEntity<String> updateApprovalStatus(
            @RequestParam String taskRefId,
            @RequestParam String approver,
            @RequestParam String status,
            @RequestParam(value = "remark", required = false) String remark
    ) {
        try {
            service.updateApprovalStatus(
                    taskRefId,
                    approver,
                    status,
                    remark
            );

            return ResponseEntity.ok("Approval status updated successfully");

        } catch (Exception e) {
            e.printStackTrace();

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating approval status");
        }
    }




    @GetMapping("/getConfigFiles")
    public ResponseEntity<List<String>> getConfigFiles(@RequestParam String batchId,@RequestParam String taskNo) {

        try {

            String command = "ls /home/vegyan/Hrishi/NTT/template/generated_templates/ | grep '" + batchId + "' | grep '" + taskNo + "'";

            String result = SSHConnection.execute(command);

            List<String> files = new ArrayList<>();

            if (result != null && !result.isEmpty()) {
                files = Arrays.asList(result.split("\n"));
            }

            return ResponseEntity.ok(files);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }



    @GetMapping("/viewConfigPdf")
    public ResponseEntity<byte[]> viewConfigPdf(@RequestParam String fileName) {

        try {

            String remotePath = "/home/vegyan/Hrishi/NTT/template/generated_templates/" + fileName;

            // read file using SSH
            String command = "cat " + remotePath;
            String content = SSHConnection.execute(command);

            if (content == null || content.isEmpty()) {
                return ResponseEntity.notFound().build();
            }


            byte[] fileBytes = content.getBytes(StandardCharsets.UTF_8);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_PLAIN);
            headers.setContentDisposition(
                    ContentDisposition.attachment().filename(fileName).build()
            );

            return new ResponseEntity<>(fileBytes, headers, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/updateOrderStatus")
    public ResponseEntity<String> updateOrderStatus(
            @RequestParam String taskNo,
            @RequestParam String circuitId,
            @RequestParam String username,
            @RequestParam String status,
            @RequestParam String remark) {

        try {

            service.updateOrderStatus(
                    taskNo,
                    circuitId,
                    username,
                    status,
                    remark
            );

            return ResponseEntity.ok("Order status updated successfully");

        } catch (Exception e) {

            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Failed to update order status");
        }
    }


    @PostMapping("/send-mail-for-templateapproval-status")
    public ResponseEntity<String> sendConfigStatusMail(
            @RequestBody Map<String, String> request) {

        try {
            String taskRefId = request.get("task_ref_id");
            String taskNumber = request.get("task_number");
            String username1 = request.get("username1");
            String username2 = request.get("username2");
            String status = request.get("status");

            //  Validation
            if (taskRefId == null || taskNumber == null ||
                    username1 == null || username2 == null || status == null) {
                return ResponseEntity.badRequest()
                        .body("Missing required parameters");
            }

            String scriptPath = "/home/vegyan/Hrishi/NTT/Email_scripts/NTT_Config_StatusMail.py";

            //  Build command
            String command = String.format(
                    "python3.12 %s '%s' '%s' '%s' '%s' '%s'",
                    scriptPath,
                    taskRefId,
                    taskNumber,
                    username1,
                    username2,
                    status
            );

            String output = SSHConnection.execute(command);

            return ResponseEntity.ok(
                    "Status mail script executed successfully. Output: " + output
            );

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Failed to execute status mail script: " + e.getMessage());
        }
    }
}
