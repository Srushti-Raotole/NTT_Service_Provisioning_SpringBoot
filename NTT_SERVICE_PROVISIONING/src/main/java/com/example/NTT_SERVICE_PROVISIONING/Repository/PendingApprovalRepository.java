package com.example.NTT_SERVICE_PROVISIONING.Repository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;

@Repository
public class PendingApprovalRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    public List<LinkedHashMap<String, Object>> getPendingRequestsByUsername(String username) {

        try {

            System.out.println("query : call display_approval_info('" + username + "')");
            String procedure = "{call display_approval_info(?)}";

            return jdbcTemplate.query(
                    procedure,
                    new Object[]{username},
                    (rs, rowNum) -> {

                        LinkedHashMap<String, Object> row = new LinkedHashMap<>();

                        row.put("task_ref_id", rs.getString("task_ref_id"));
                        row.put("task_number", rs.getString("task_number"));
                        row.put("circuit_id", rs.getString("circuit_id"));
                        row.put("template", rs.getString("template")); // batchId
                        row.put("created_by", rs.getString("created_by"));
                        row.put("created_time", rs.getString("created_time"));
                        row.put("a_end_ip", rs.getString("a_end_ip"));
                        row.put("z_end_ip", rs.getString("z_end_ip"));


                        return row;
                    }
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error executing stored procedure get_order_details_by_username",
                    e
            );
        }
    }


    public void updateOrderStatus(String taskNo,
                                  String circuitId,
                                  String assignTo,
                                  String status,
                                  String remark) {

        System.out.println("query : call update_order_status('" + taskNo + "','" + circuitId + "','" + assignTo + "','"+ status +"','"+ remark +"')");

        String sql = "CALL update_order_status(?,?,?,?,?)";

        jdbcTemplate.update(
                sql,
                taskNo,
                circuitId,
                assignTo,
                status,
                remark
        );
    }

    public void updateApprovalStatus(String taskRefId,
                                     String approver,
                                     String status,
                                     String remark) {


        System.out.println("query : call update_approval_status('" + taskRefId + "','" + approver + "','" + status + "','"+ remark +"')");
        String sql = "CALL update_approval_status(?,?,?,?)";

        jdbcTemplate.update(
                sql,
                taskRefId,
                approver,
                status,
                remark
        );
    }
}
