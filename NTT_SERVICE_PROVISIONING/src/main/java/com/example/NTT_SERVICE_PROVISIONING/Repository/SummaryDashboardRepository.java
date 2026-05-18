package com.example.NTT_SERVICE_PROVISIONING.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public class SummaryDashboardRepository {


    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> fetchPieChartDetails(
            String template,
            Date startDate,
            Date endDate) {

        System.out.println("query : call display_summary_by_specific_time('" + template + "','" + startDate + "','"+ endDate +"')");
        String procedureCall = "CALL display_summary_by_specific_time(?, ?, ?)";

        return jdbcTemplate.queryForList(
                procedureCall,
                template,
                startDate,
                endDate
        );
    }

    public List<Map<String, Object>> fetchTableDetails(String template, Date start, Date end) {

        System.out.println("query : call display_all_details_by_specific_time('" + template + "','" + start + "','"+ end +"')");
        return jdbcTemplate.queryForList(
                "CALL display_all_details_by_specific_time(?, ?, ?)",
                template, start, end);
    }


    public List<Map<String, Object>> fetchBarChartDetails(
            String template,
            Date startDate,
            Date endDate) {

        System.out.println("query : call display_card_info('" + template + "','" + startDate + "','"+ endDate +"')");
        String procedureCall = "CALL display_card_info(?, ?, ?)";

        return jdbcTemplate.queryForList(
                procedureCall,
                template,
                startDate,
                endDate
        );
    }
}
