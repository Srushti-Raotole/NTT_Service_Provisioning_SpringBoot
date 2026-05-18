package com.example.NTT_SERVICE_PROVISIONING.Controller;


import com.example.NTT_SERVICE_PROVISIONING.Model.Login;
import com.example.NTT_SERVICE_PROVISIONING.Service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Service_Provisioning")
public class LoginController {

    @Autowired
    private LoginService service;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login loginRequest) {
        return ResponseEntity.ok(service.authenticate(loginRequest));
    }
}
