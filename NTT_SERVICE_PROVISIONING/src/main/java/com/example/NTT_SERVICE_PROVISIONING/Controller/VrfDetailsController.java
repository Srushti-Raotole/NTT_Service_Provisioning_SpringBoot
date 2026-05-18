package com.example.NTT_SERVICE_PROVISIONING.Controller;


import com.example.NTT_SERVICE_PROVISIONING.Service.VrfDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Service_Provisioning")
public class VrfDetailsController {
    @Autowired
    private VrfDetailsService service;


    @GetMapping("/vrf-details")
    public ResponseEntity<?> getVrfDetails() {
        return ResponseEntity.ok(service.getVrfDetails());
    }
}
