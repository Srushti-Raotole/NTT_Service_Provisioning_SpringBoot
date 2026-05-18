package com.example.NTT_SERVICE_PROVISIONING.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReactController {

    @GetMapping({
            "/",
            "/login",
            "/dashboard",
            "/order-details",
            "/pending-approval",
            "/vrf-details",
            "/order-input",
            "/{path:[^\\.]*}",
            "/**/{path:[^\\.]*}"
    })
    public String redirect() {
        return "forward:/index.html";
    }

}
