package com.example.NTT_SERVICE_PROVISIONING.Repository;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
public class OrderInputRepository {


    @Autowired
   private JdbcTemplate jdbcTemplate;



    public List<Map<String, Object>> fetchServiceType() {
        System.out.println("query : CALL display_service_type()");
        return jdbcTemplate.queryForList("CALL display_service_type()");
    }

    public List<Map<String, Object>> fetchLocationDetails() {
        System.out.println("query : CALL display_location_details()");
        return jdbcTemplate.queryForList("CALL display_location_details()");

    }


    public List<Map<String, Object>> fetchCustomerDetails() {
        System.out.println("query : CALL display_existing_cust_info()");
        return jdbcTemplate.queryForList("CALL display_existing_cust_info()");

    }

    public List<LinkedHashMap<String, Object>> getEndIpByLocation(String Location) {

        try {

            System.out.println("query : call display_node_details('" + Location + "')");

            String procedure = "{call display_node_details(?)}";

            return jdbcTemplate.query(
                    procedure,
                    new Object[]{Location},
                    (rs, rowNum) -> {

                        LinkedHashMap<String, Object> row = new LinkedHashMap<>();

                        row.put("nodeid", rs.getString("nodeid"));
                        return row;
                    }
            );

        } catch (Exception e) {
            throw new RuntimeException("Error executing stored procedure display_node_details", e);
        }
    }

    public List<LinkedHashMap<String, Object>> getEndMuxDetails(String EndLocation,String EndIpAddress) {

        try {

            System.out.println(
                    "query : call display_mux_details('" + EndLocation + "','" + EndIpAddress + "')"
            );
            String procedure = "{call display_mux_details(?,?)}";

            return jdbcTemplate.query(
                    procedure,
                    new Object[]{EndLocation,EndIpAddress},
                    (rs, rowNum) -> {

                        LinkedHashMap<String, Object> row = new LinkedHashMap<>();

                        row.put("muxDeatils", rs.getString("IfDescr"));

                        return row;
                    }
            );

        } catch (Exception e) {
            throw new RuntimeException("Error executing stored procedure display_node_details", e);
        }
    }

    public List<LinkedHashMap<String, Object>> getUnitsDetails(String EndIpAddress,String EndInterface) {

        try {
            System.out.println("query : call display_unit_detail('" + EndIpAddress + "','"+ EndInterface +"')");
            String procedure = "{call display_unit_detail(?,?)}";

            return jdbcTemplate.query(
                    procedure,
                    new Object[]{EndIpAddress,EndInterface},
                    (rs, rowNum) -> {

                        LinkedHashMap<String, Object> row = new LinkedHashMap<>();

                        row.put("unitDeatils", rs.getString("unit"));

                        return row;
                    }
            );

        } catch (Exception e) {
            throw new RuntimeException("Error executing stored procedure display_node_details", e);
        }
    }


    public void insertOrder(Map<String, Object> orderData) {
        String procedureCall = "{call ntt_insert_order_info(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";

        jdbcTemplate.update(procedureCall,
                orderData.get("In_task_ref_id"),
                orderData.get("In_task_number"),
                orderData.get("In_circuit_id"),
                orderData.get("In_cust_name"),
                orderData.get("In_template"),
                orderData.get("In_template_desc"),
                orderData.get("In_bw"),
                orderData.get("In_a_end_location"),
                orderData.get("In_z_end_location"),
                orderData.get("In_a_end_ip"),
                orderData.get("In_z_end_ip"),
                orderData.get("In_a_end_interface"),
                orderData.get("In_z_end_interface"),
                orderData.get("In_mac_limit"),

                // UPDATED UNITS
                orderData.get("In_a_end_unit"),
                orderData.get("In_z_end_unit"),

                orderData.get("In_line_item"),
                orderData.get("In_description"),
                orderData.get("In_type"),
                orderData.get("In_assign_to"),

                orderData.get("In_customer_type"),

                orderData.get("In_new_vrf_name"),
                orderData.get("In_vlan_range"),
                orderData.get("In_vlan_range_1"),
                orderData.get("In_vlan_range_2")
        );
    }

}
