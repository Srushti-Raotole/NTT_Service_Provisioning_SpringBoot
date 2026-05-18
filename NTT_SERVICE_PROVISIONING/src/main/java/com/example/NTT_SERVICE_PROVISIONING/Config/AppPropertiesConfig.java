//package com.example.NTT_SERVICE_PROVISIONING.Config;
//
//import jakarta.annotation.PostConstruct;
//import lombok.Data;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.util.Properties;
//@Data
//@Configuration
//public class AppPropertiesConfig {
//    private String REDIS_IP;
//    @Value("${app.config-file-path}")
//    private String CONFIG_FILE_PATH;
//    private String DBSOURCE1_IP;
//    private String DBSOURCE1_USER;
//    private String DBSOURCE1_PASS;
//    private String APAC_CIENA_URL;
//    private String APAC_CIENA_USER;
//    private String APAC_CIENA_PASS;
//    private String NEC_IP;
//    private String NEC_USER;
//    private String NEC_PASS;
//    private String VEGAYAN_IP;
//    private String VEGAYAN_USER;
//    private String VEGAYAN_PASS;
//
//    @PostConstruct
//    private void init() {
//        loadProperties();
//        // 🔍 Mandatory verification log
//    }
//    private void loadProperties() {
//        Properties properties = new Properties();
//        File file = new File(CONFIG_FILE_PATH);
//        if (!file.exists()) {
//            System.err.println("Configuration file not found: " + CONFIG_FILE_PATH);
//            return;
//        }
//        System.out.println("Configuration file found: " + CONFIG_FILE_PATH);
//        try (FileInputStream fileInput = new FileInputStream(file)) {
//            properties.load(fileInput);
//            REDIS_IP = properties.getProperty("redisIp");
//            DBSOURCE1_IP = properties.getProperty("db1.url");
//            DBSOURCE1_USER = properties.getProperty("db1.username");
//            DBSOURCE1_PASS = properties.getProperty("db1.password");
//            APAC_CIENA_URL = properties.getProperty("apacCienaDbUrl");
//            APAC_CIENA_USER = properties.getProperty("apacCienaDbUsername");
//            APAC_CIENA_PASS = properties.getProperty("apacCienaDbPassword");
//            NEC_IP = properties.getProperty("necDbUrl");
//            NEC_USER = properties.getProperty("necDbUsername");
//            NEC_PASS = properties.getProperty("necDbPassword");
//            VEGAYAN_IP = properties.getProperty("vegayanDbUrl");
//            VEGAYAN_USER = properties.getProperty("vegayanDbUsername");
//            VEGAYAN_PASS = properties.getProperty("vegayanDbPassword");
//        } catch (IOException e) {
//            throw new RuntimeException("Failed to load DB configuration file", e);
//        }
//    }
//}
//
//
