package com.example.NTT_SERVICE_PROVISIONING.Controller;


import com.example.NTT_SERVICE_PROVISIONING.Config.SSHConnection;
import com.example.NTT_SERVICE_PROVISIONING.Service.OrderDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/Service_Provisioning")
//@CrossOrigin(origins = "http://localhost:5174")
public class OrderDetailsController {

    @Autowired
    private OrderDetailsService service;


    @GetMapping("/Task_No")
    public List<Map<String, Object>> getTaskNo() {
        return service.getTaskNo();
    }



    @GetMapping("/Batch-Id")
    public List<Map<String, Object>> getBatchid() {
        return service.getBatchId();
    }

    @GetMapping("/TaskNo-From-BatchId")
    public List<Map<String, Object>> getTaskNosByBatchId(
            @RequestParam String batchId) {

        return service.getTaskNosFromBatchId(batchId);
    }

    @GetMapping("/Batch-ID-From-TaskNo")
    public List<Map<String, Object>> getBatchidFromTaskNo(
            @RequestParam String taskNumber) {
        return service.getBatchIDFromTaskNO(taskNumber);
    }


    @GetMapping("/Circuit_ID")
    public List<Map<String, Object>> getCircuitID(
            @RequestParam String taskNumber) {
        return service.getCircuitID(taskNumber);
    }



    @GetMapping("/Current_Status_Details")
    public List<LinkedHashMap<String, Object>> getOrderDetails(
            @RequestParam String taskNumber,
            @RequestParam String circuitId) {

        return service.getOrderDetails(taskNumber, circuitId);
    }



    @GetMapping("/get-config-file-with-ip")
    public ResponseEntity<String> getConfigFile(
            @RequestParam String batchId,
            @RequestParam String nodeIp,
    @RequestParam String taskNo) {

        try {

            String ipFormatted = nodeIp.replace(".", "_");

            String filePath = "/home/vegyan/Hrishi/NTT/template/generated_templates/"
                    + batchId + "_" + ipFormatted + "_" + taskNo + "_config.txt";

            String command = "cat " + filePath;

            String result = SSHConnection.execute(command);

            if (result == null || result.trim().isEmpty()) {
                return ResponseEntity.ok("File not found");
            }

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error reading config file");
        }
    }
}
