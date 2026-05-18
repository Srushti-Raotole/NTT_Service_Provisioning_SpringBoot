package com.example.NTT_SERVICE_PROVISIONING.Controller;


import com.example.NTT_SERVICE_PROVISIONING.Service.OrderValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Service_Provisioning")
public class OrderValidationController {

    @Autowired
    private OrderValidationService service;

//    @GetMapping("/fetchOrderValidationDetails")
//    public ResponseEntity<?> fetchNetworkValidation(
//            @RequestParam String taskNo,
//            @RequestParam String circuitId) {
//
//        try {
//
//            Map<String, Object> requestData = new HashMap<>();
//            requestData.put("In_task_number", taskNo);
//            requestData.put("In_circuit_id", circuitId);
//
//            List<Map<String, Object>> result = service.getOrderValidationDetails(requestData);
//
//            return ResponseEntity.ok(result);
//
//        } catch (Exception e) {
//
//            e.printStackTrace();
//
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(e.getMessage());
//        }
//    }


//    @PostMapping("/fetchOrderValidationDetails")
//    public ResponseEntity<List<Map<String, Object>>> fetchValidationDetails(
//            @RequestBody Map<String, Object> requestData) {
//
//        List<Map<String, Object>> response = service.getNetworkValidationDetails(requestData);
//        return ResponseEntity.ok(response);
//    }

    @PostMapping("/fetchOrderValidationDetails")
    public ResponseEntity<List<Map<String, Object>>> fetchValidationDetails(
            @RequestBody Map<String, Object> requestData) {

        try {
            List<Map<String, Object>> response = service.getNetworkValidationDetails(requestData);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }
}
