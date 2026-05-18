package com.example.NTT_SERVICE_PROVISIONING.Controller;

import com.example.NTT_SERVICE_PROVISIONING.Config.SSHConnection;
import com.example.NTT_SERVICE_PROVISIONING.Service.OrderInputService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Service_Provisioning")
//@CrossOrigin(origins = "http://localhost:5174")
public class OrderInputController {



    @Autowired
    private OrderInputService service;

    @GetMapping("/Service-Type")
    public List<Map<String, Object>> getServiceType() {
        return service.getServiceType();
    }

    @GetMapping("/Location-Details")
    public List<Map<String, Object>> getLocationDetails() {
        return service.getLocationDetails();
    }


    @GetMapping("/Customer-Details")
    public List<Map<String, Object>> getCustomerDetails() {
        return service.getCustomerDetails();
    }


    @GetMapping("/End_IPAddress")
    public ResponseEntity<?> getendIp(@RequestParam("EndLocation") String EndLocation) {
        return ResponseEntity.ok(
                service.getEndIpByLocation(EndLocation)
        );
    }


    @GetMapping("/End_MuxDetails")
    public ResponseEntity<?> getEndIp(@RequestParam("EndLocation") String EndLocation,
                                       @RequestParam("EndIpAddress") String EndIpAddress) {
        return ResponseEntity.ok(
                service.getEndMuxDetails(EndLocation,EndIpAddress)
        );
    }


    @GetMapping("/units")
    public ResponseEntity<?> getUnits(

            @RequestParam("EndIpAddress") String EndIpAddress,
            @RequestParam("EndInterface") String EndInterface) {

        return ResponseEntity.ok(
                service.getUnits( EndIpAddress, EndInterface)
        );
    }

    @PostMapping("/SaveOrder")
    public ResponseEntity<String> saveOrder(@RequestBody Map<String, Object> orderData) {
        try {
            service.saveOrder(orderData);
            return ResponseEntity.ok("Order saved successfully!");
        } catch (Exception e) {
            e.printStackTrace(); // important
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }



//    @GetMapping("/order-validation")
//    public String runValidation(@RequestParam String batchId) {
//
//        try {
//            String pythonCommand = String.format(
//                    "python3.12 /home/vegyan/Hrishi/Provisioning_Scripts/validation.py %s",
//                    batchId
//            );
//
//            String rawOutput = SSHConnection.execute(pythonCommand);
//
//            //  Directly return output (no filtering)
//            return rawOutput;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return "Error: " + e.getMessage();
//        }
//    }


}
