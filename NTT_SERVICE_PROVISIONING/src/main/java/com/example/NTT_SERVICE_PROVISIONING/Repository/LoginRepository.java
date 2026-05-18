package com.example.NTT_SERVICE_PROVISIONING.Repository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class LoginRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getAllUsersFromProc() {
        System.out.println("query : call show_users()");
        String sql = "CALL show_users()";
        return jdbcTemplate.queryForList(sql);
    }
}
