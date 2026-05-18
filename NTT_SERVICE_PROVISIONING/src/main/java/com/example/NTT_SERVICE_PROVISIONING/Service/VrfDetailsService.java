package com.example.NTT_SERVICE_PROVISIONING.Service;

import com.example.NTT_SERVICE_PROVISIONING.Repository.VrfDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class VrfDetailsService {

    @Autowired
    private VrfDetailsRepository repository;



    public Map<String, Object> getVrfDetails() {
        Map<String, Object> response = new HashMap<>();


        response.put("tableData", repository.fetchVrfDetails());

        return response;
    }
}
