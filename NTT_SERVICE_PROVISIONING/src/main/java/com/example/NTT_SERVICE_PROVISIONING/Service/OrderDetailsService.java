package com.example.NTT_SERVICE_PROVISIONING.Service;

import com.example.NTT_SERVICE_PROVISIONING.Repository.OrderDetailsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderDetailsService  {

    @Autowired
    private OrderDetailsRepository repository;



    public List<Map<String, Object>> getTaskNo() {
        return repository.fetchTaskNO();
    }

    public List<Map<String, Object>> getBatchId() {
        return repository.fetchBatchid();
    }

    public List<Map<String, Object>> getTaskNosFromBatchId(String batchId) {
        return repository.fetchTaskNosFromBatchId(batchId);
    }

    public List<Map<String, Object>> getBatchIDFromTaskNO(String taskNumber) {
        return repository.fetchBatchIDFromTaskNo(taskNumber);
    }

    public List<Map<String, Object>> getCircuitID(String taskNumber) {
        return repository.fetchCircuitID(taskNumber);
    }



    public List<LinkedHashMap<String, Object>>
    getOrderDetails(String taskNumber, String circuitId) {

        return repository.getOrderDetailsByTaskAndCircuit(taskNumber, circuitId);
    }
}
