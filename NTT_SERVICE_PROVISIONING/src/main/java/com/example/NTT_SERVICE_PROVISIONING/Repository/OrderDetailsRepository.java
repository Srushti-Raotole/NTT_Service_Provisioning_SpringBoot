package com.example.NTT_SERVICE_PROVISIONING.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
public class OrderDetailsRepository {


    @Autowired
    private JdbcTemplate jdbcTemplate;


    public List<Map<String, Object>> fetchTaskNO() {
        System.out.println("query : CALL display_task_details()");
        return jdbcTemplate.queryForList("CALL display_task_details()");
    }

    public List<Map<String, Object>> fetchBatchid() {
        System.out.println("query : CALL display_batch_details()");
        return jdbcTemplate.queryForList("CALL display_batch_details()");
    }


    public List<Map<String, Object>> fetchTaskNosFromBatchId(String batchId) {

        System.out.println("query : call display_task_info_by_batch('" + batchId + "')");

        String sql = "CALL display_task_info_by_batch(?)";
        return jdbcTemplate.queryForList(sql, batchId);
    }

    public List<Map<String, Object>> fetchBatchIDFromTaskNo(String taskNumber) {

        System.out.println("query : call display_batch_info_by_task_number('" + taskNumber + "')");
        String sql = "CALL display_batch_info_by_task_number(?)";
        return jdbcTemplate.queryForList(sql, taskNumber);
    }


    public List<Map<String, Object>> fetchCircuitID(String taskNumber) {
        System.out.println("query : call display_circuit_details('" + taskNumber + "')");
        String sql = "CALL display_circuit_details(?)";
        return jdbcTemplate.queryForList(sql, taskNumber);
    }



    public List<LinkedHashMap<String, Object>>
    getOrderDetailsByTaskAndCircuit(String taskNumber, String circuitId) {

        try {

            System.out.println("query : call display_current_status_with_circuit('" + taskNumber + "','" + circuitId + "')");

            String procedure = "{call display_current_status_with_circuit(?, ?)}";

            return jdbcTemplate.query(
                    procedure,
                    new Object[]{taskNumber, circuitId},
                    (rs, rowNum) -> {

                        LinkedHashMap<String, Object> row = new LinkedHashMap<>();

                        row.put("task_ref_id", rs.getString("task_ref_id"));
                        row.put("task_number", rs.getString("task_number"));
                        row.put("circuit_id", rs.getString("circuit_id"));
                        row.put("cust_name", rs.getString("cust_name"));
                        row.put("template", rs.getString("template"));
                        row.put("template_desc", rs.getString("template_desc"));
                        row.put("bw", rs.getObject("bw"));
                        row.put("a_end_location", rs.getString("a_end_location"));
                        row.put("z_end_location", rs.getString("z_end_location"));
                        row.put("a_end_ip", rs.getString("a_end_ip"));
                        row.put("z_end_ip", rs.getString("z_end_ip"));
                        row.put("a_end_interface", rs.getString("a_end_interface"));
                        row.put("z_end_interface", rs.getString("z_end_interface"));
                        row.put("a_end_unit", rs.getString("a_end_unit"));
                        row.put("z_end_unit", rs.getString("z_end_unit"));
                        row.put("mac_limit", rs.getObject("mac_limit"));
                        row.put("description", rs.getObject("description"));
                        row.put("customer_type", rs.getObject("customer_type"));
                        row.put("line_item", rs.getString("line_item"));
                        row.put("type", rs.getString("type"));
                        row.put("order_state", rs.getString("order_state"));
                        row.put("remark", rs.getString("remark"));
                        row.put("category", rs.getString("category"));
                        row.put("created_time", rs.getString("created_time"));
                        row.put("order_last_updated", rs.getString("order_last_updated"));
                        row.put("created_by", rs.getString("created_by"));
                        row.put("current_assigned_to", rs.getString("current_assigned_to"));
                        row.put("aging", rs.getString("aging"));
                        row.put("new_vrf_name", rs.getString("new_vrf_name"));
                        row.put("vlan_range", rs.getString("vlan_range"));
                        row.put("vlan_range_1", rs.getString("vlan_range_1"));
                        row.put("approver", rs.getString("approver"));
                        return row;
                    }
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error executing stored procedure display_current_status_with_circuit",
                    e
            );
        }
    }



}
