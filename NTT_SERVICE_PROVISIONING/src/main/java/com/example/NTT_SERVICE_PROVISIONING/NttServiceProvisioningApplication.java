package com.example.NTT_SERVICE_PROVISIONING;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;


@SpringBootApplication
public class NttServiceProvisioningApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(NttServiceProvisioningApplication.class, args);
	}

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(NttServiceProvisioningApplication.class);
    }

}
