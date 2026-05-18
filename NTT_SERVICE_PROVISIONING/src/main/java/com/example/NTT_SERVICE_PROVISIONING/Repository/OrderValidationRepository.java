package com.example.NTT_SERVICE_PROVISIONING.Repository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class OrderValidationRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

//    public List<Map<String, Object>> fetchOrderValidationDetails(Map<String, Object> requestData) {
//
//        Object taskNumber = requestData.get("In_task_number");
//        Object circuitId = requestData.get("In_circuit_id");
//        System.out.println(
//                "query : call display_network_validation('"
//                        + taskNumber + "','" + circuitId + "')"
//        );
//
//        String procedureCall = "{call display_network_validation(?,?)}";
//
//        return jdbcTemplate.queryForList(
//                procedureCall,
//                requestData.get("In_task_number"),
//                requestData.get("In_circuit_id")
//        );
//    }



    public List<Map<String, Object>> fetchNetworkValidationDetails(Map<String, Object> requestData) {

        String procedureCall = "{call do_validation(?,?,?,?,?,?,?,?)}";

        return jdbcTemplate.queryForList(
                procedureCall,
                requestData.get("In_task_ref_id"),
                requestData.get("In_task_number"),
                requestData.get("In_circuit_id"),
                requestData.get("In_cust_name"),
                requestData.get("In_a_end_ip"),
                requestData.get("In_a_end_interface"),
                requestData.get("In_z_end_ip"),
                requestData.get("In_z_end_interface")
        );
    }

}
