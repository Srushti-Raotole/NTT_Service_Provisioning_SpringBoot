package com.example.NTT_SERVICE_PROVISIONING.Service;

import com.example.NTT_SERVICE_PROVISIONING.Repository.PendingApprovalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;

@Service
public class PendingApprovalService {

    @Autowired
private PendingApprovalRepository repository;
    public List<LinkedHashMap<String, Object>> getPendingRequestsByUsername(String username) {

        return repository.getPendingRequestsByUsername(username);
    }


    public void updateOrderStatus(String taskNo,
                                  String circuitId,
                                  String assignTo,
                                  String status,
                                  String remark) {

        repository.updateOrderStatus(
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

        repository.updateApprovalStatus(
                taskRefId,
                approver,
                status,
                remark
        );
    }

}
