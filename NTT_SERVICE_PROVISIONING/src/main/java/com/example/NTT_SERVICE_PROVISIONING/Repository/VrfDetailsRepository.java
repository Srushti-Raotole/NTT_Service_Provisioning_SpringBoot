package com.example.NTT_SERVICE_PROVISIONING.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class VrfDetailsRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;


    public List<Map<String, Object>> fetchVrfDetails() {

        System.out.println("query : call display_vprn_tbl()");
        return jdbcTemplate.queryForList("CALL display_vprn_tbl()");
    }
}
