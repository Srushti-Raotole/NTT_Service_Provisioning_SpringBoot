package com.example.NTT_SERVICE_PROVISIONING.Service;



import com.example.NTT_SERVICE_PROVISIONING.Repository.SummaryDashboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SummaryDashboardService {

    @Autowired
    private SummaryDashboardRepository repository;

    public Map<String, Object> getDashboardData(String template, Date start, Date end) {
        Map<String, Object> response = new HashMap<>();

        response.put("pieData", repository.fetchPieChartDetails(template, start, end));
        response.put("tableData", repository.fetchTableDetails(template, start, end));

        response.put("barData", repository.fetchBarChartDetails(template, start, end));
        return response;
    }


}
