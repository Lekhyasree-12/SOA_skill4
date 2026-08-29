package soa.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import soa.model.Signup;
import soa.repo.SignupRepo;

@Service
public class SignupService {

    SignupRepo SR;

    public SignupService(SignupRepo SR) {
        this.SR = SR;
    }

    public Object signup(Signup signup) {

        Map<String, Object> response = new HashMap<>();

        // Check signup fields
        if (signup.getUsername() == null ||
                signup.getUsername().isBlank() ||
                signup.getEmail() == null ||
                signup.getEmail().isBlank() ||
                signup.getPassword() == null ||
                signup.getPassword().isBlank()) {

            response.put("code", 400);
            response.put("message", "Some Data Missing");
            return response;
        }

        // Check username already exists
        if (SR.existsById(signup.getUsername())) {

            response.put("code", 409);
            response.put("message", "Username Already Exist");
            return response;
        }

        // Save signup data
        SR.save(signup);

        // Create account in AccountModule
        try {

        	Map<String, Object> account = new HashMap<>();

        	account.put("username", signup.getUsername());
        	account.put("password", signup.getPassword());
        	account.put("balance", signup.getBalance());

        	RestClient client = RestClient.create();

        	String accountResponse = client.post()
        	        .uri("http://localhost:8083/account/signup")
        	        .contentType(MediaType.APPLICATION_JSON)
        	        .body(account)
        	        .retrieve()
        	        .body(String.class);

            System.out.println("AccountModule response: " + accountResponse);

        } catch (Exception e) {

            System.out.println("Account creation failed: " + e.getMessage());
        }

        response.put("code", 200);
        response.put("status", "Signup Successful");
        response.put("username", signup.getUsername());

        return response;
    }

    public Object getUser(String username) {

        Map<String, Object> response = new HashMap<>();

        Signup signup = SR.findByUsername(username);

        if (signup == null) {

            response.put("code", 404);
            response.put("message", "User not found");
            return response;
        }

        response.put("code", 200);
        response.put("username", signup.getUsername());
        response.put("email", signup.getEmail());
        response.put("password", signup.getPassword());

        return response;
    }
}