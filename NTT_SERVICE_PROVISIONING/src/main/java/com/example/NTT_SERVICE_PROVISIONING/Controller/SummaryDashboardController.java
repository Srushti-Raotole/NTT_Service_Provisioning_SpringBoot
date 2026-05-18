package com.example.NTT_SERVICE_PROVISIONING.Controller;


import com.example.NTT_SERVICE_PROVISIONING.Service.SummaryDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Service_Provisioning")
//@CrossOrigin(origins = "http://localhost:5174")
public class SummaryDashboardController {


    @Autowired
    private SummaryDashboardService service;


    @GetMapping("/dashboard-data")
    public ResponseEntity<?> getDashboardData(
            @RequestParam String template,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {

        return ResponseEntity.ok(service.getDashboardData(template, startDate, endDate));
    }
}
