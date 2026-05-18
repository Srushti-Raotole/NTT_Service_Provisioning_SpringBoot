//package com.example.NTT_SERVICE_PROVISIONING.Config;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.jdbc.DataSourceBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.jdbc.core.JdbcTemplate;
//
//import javax.sql.DataSource;
//
//@Configuration
//public class MultiDataSourceConfig {
//
//    @Autowired
//    private AppPropertiesConfig appPropertiesConfig;
//
//    @Bean(name = "db1DataSource")
//    public DataSource db1DataSource() {
//        return DataSourceBuilder.create()
//                .url(appPropertiesConfig.getDBSOURCE1_IP())
//                .username(appPropertiesConfig.getDBSOURCE1_USER())
//                .password(appPropertiesConfig.getDBSOURCE1_PASS())
//                .driverClassName("com.mysql.cj.jdbc.Driver")
//                .build();
//    }
//
//    @Bean(name = "apacCienaDataSource")
//    public DataSource apacCienaDataSource() {
//
////        System.out.println("APAC FINAL URL = " + appPropertiesConfig.getAPAC_CIENA_URL());
//
//        return DataSourceBuilder.create()
//                .url(appPropertiesConfig.getAPAC_CIENA_URL())
//                .username(appPropertiesConfig.getAPAC_CIENA_USER())
//                .password(appPropertiesConfig.getAPAC_CIENA_PASS())
//                .driverClassName("com.mysql.cj.jdbc.Driver")
//                .build();
//    }
//    @Bean(name = "serviceInventoryDBDataSource")
//    public DataSource serviceInventoryDBDataSource() {
//        return DataSourceBuilder.create()
//                .url(appPropertiesConfig.getNEC_IP())
//                .username(appPropertiesConfig.getNEC_USER())
//                .password(appPropertiesConfig.getNEC_PASS())
//                .driverClassName("com.mysql.cj.jdbc.Driver")
//                .build();
//    }
//
//    @Bean(name = "vegayanDataSource")
//    public DataSource vegayanDataSource() {
//        return DataSourceBuilder.create()
//                .url(appPropertiesConfig.getVEGAYAN_IP())
//                .username(appPropertiesConfig.getVEGAYAN_USER())
//                .password(appPropertiesConfig.getVEGAYAN_PASS())
//                .driverClassName("com.mysql.cj.jdbc.Driver")
//                .build();
//    }
//
//    @Bean(name = "apacCienaDbSource")
//    public JdbcTemplate apacCienaJdbcTemplate(@Qualifier("apacCienaDataSource") DataSource ds) {
//        return new JdbcTemplate(ds);
//    }
//    @Bean(name = "vegayanDbSource")
//    public JdbcTemplate vegayanJdbcTemplate(@Qualifier("vegayanDataSource") DataSource ds) {
//        return new JdbcTemplate(ds);
//    }
//    @Bean(name = "serviceInventoryDB")
//    public JdbcTemplate necJdbcTemplate(@Qualifier("serviceInventoryDBDataSource") DataSource ds) {
//        return new JdbcTemplate(ds);
//    }
//
//    @Bean(name = "db1JdbcTemplate")
//    public JdbcTemplate db1JdbcTemplate(@Qualifier("db1DataSource") DataSource ds) {
//        return new JdbcTemplate(ds);
//    }
//}