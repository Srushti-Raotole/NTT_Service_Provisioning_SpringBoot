package com.example.NTT_SERVICE_PROVISIONING.Service;


import com.example.NTT_SERVICE_PROVISIONING.Model.Login;
import com.example.NTT_SERVICE_PROVISIONING.Repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class LoginService {

    @Autowired
    private LoginRepository repo;

    public Map<String, Object> authenticate(Login loginRequest) {

        List<Map<String, Object>> users = repo.getAllUsersFromProc();

        boolean usernameFound = false;

        for (Map<String, Object> row : users) {

            String username = row.get("Username").toString();
            String password = row.get("Password").toString();

            //  Check username
            if (username.equals(loginRequest.getUsername())) {
                usernameFound = true;

                //  Check password
                if (password.equals(loginRequest.getPassword())) {
                    return Map.of(
                            "success", true,
                            "username", username
                    );
                } else {
                    return Map.of(
                            "success", false,
                            "message", "Invalid Password"
                    );
                }
            }
        }

        //  Username not found
        if (!usernameFound) {
            return Map.of(
                    "success", false,
                    "message", "Login Failed"
            );
        }

        return Map.of(
                "success", false,
                "message", "Login Failed"
        );
    }
}
