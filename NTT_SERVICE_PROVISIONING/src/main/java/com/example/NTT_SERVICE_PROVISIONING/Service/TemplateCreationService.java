package com.example.NTT_SERVICE_PROVISIONING.Service;


import com.example.NTT_SERVICE_PROVISIONING.Repository.TemplateCreationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TemplateCreationService {

    @Autowired
    private TemplateCreationRepository templateRepository;

    public List<Map<String, Object>> getTemplateConfig(String solutionType) {
        return templateRepository.fetchTemplateConfig(solutionType);
    }

    public List<Map<String, Object>> getUsernameFromTaskNo(String taskNumber) {
        return templateRepository.fetchUsernameUsingTaskNo(taskNumber);
    }

    public List<Map<String, Object>> getUsername() {
        return templateRepository.fetchUsername();
    }

    public  int assignBatchToUser(String batchId, String username) {
        return templateRepository.assignBatchToUser(batchId, username);
    }
}
