package com.example.NTT_SERVICE_PROVISIONING.Service;


import com.example.NTT_SERVICE_PROVISIONING.Repository.OrderValidationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OrderValidationService {

    @Autowired
    private OrderValidationRepository repository;

//    public List<Map<String, Object>> getOrderValidationDetails(Map<String, Object> requestData) {
//
//        return repository.fetchOrderValidationDetails(requestData);
//
//    }

//    public List<Map<String, Object>> getNetworkValidationDetails(Map<String, Object> requestData) {
//        return repository.fetchNetworkValidationDetails(requestData);
//    }

    public List<Map<String, Object>> getNetworkValidationDetails(Map<String, Object> requestData) {
        return repository.fetchNetworkValidationDetails(requestData);
    }
}
