package com.example.NTT_SERVICE_PROVISIONING.Service;


import com.example.NTT_SERVICE_PROVISIONING.Repository.OrderInputRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderInputService {

    @Autowired
    private OrderInputRepository repository;


    public List<Map<String, Object>> getServiceType() {
        return repository.fetchServiceType();
    }

    public List<Map<String, Object>> getLocationDetails() {
        return repository.fetchLocationDetails();
    }

    public List<Map<String, Object>> getCustomerDetails() {
        return repository.fetchCustomerDetails();
    }

    public List<LinkedHashMap<String, Object>> getEndIpByLocation(String EndLocation) {
        return repository.getEndIpByLocation(EndLocation);
    }

    public List<LinkedHashMap<String, Object>> getEndMuxDetails(String EndLocation,String EndIpAddress) {
        return repository.getEndMuxDetails(EndLocation,EndIpAddress);
    }


    public List<LinkedHashMap<String, Object>> getUnits( String EndIpAddress, String EndInterface) {
        return repository.getUnitsDetails( EndIpAddress, EndInterface);
    }
    public void saveOrder(Map<String, Object> orderData) {
        repository.insertOrder(orderData);
    }

}
