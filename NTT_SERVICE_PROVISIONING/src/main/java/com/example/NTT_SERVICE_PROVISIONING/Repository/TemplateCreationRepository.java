package com.example.NTT_SERVICE_PROVISIONING.Repository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class TemplateCreationRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> fetchTemplateConfig(String solutionType) {

        System.out.println(
                "query : call display_template('" + solutionType + "')"
        );
        String procedureCall = "{call display_template(?)}";

        return jdbcTemplate.queryForList(
                procedureCall,
                solutionType
        );
    }

    public List<Map<String, Object>> fetchUsernameUsingTaskNo(String taskNumber) {
        System.out.println(
                "query : call display_approval_info_by_task_number('" + taskNumber + "')"
        );

        String sql = "CALL display_approval_info_by_task_number(?)";
        return jdbcTemplate.queryForList(sql, taskNumber);
    }

    public List<Map<String, Object>> fetchUsername() {

        System.out.println("query : call display_user_info()");

        String procedureCall = "{call display_user_info()}";

        return jdbcTemplate.queryForList(
                procedureCall

        );
    }

    public int assignBatchToUser(String batchId, String username) {
        try {

            System.out.println(
                    "query : call approval_info_insert('" + batchId + "','" + username + "')"
            );
            String procedure = "{call approval_info_insert(?, ?)}";

            return jdbcTemplate.update(
                    procedure,
                    batchId,
                    username
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error executing stored procedure assign_batch_to_user",
                    e
            );
        }
    }
}
