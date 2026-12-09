package com.example.acme_api_consumer.service;

import com.example.acme_api_consumer.dto.LoginRequest;
import com.example.acme_api_consumer.model.User;
import com.example.acme_api_consumer.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    final private UserRepository userRepository;
    public LoginUser(LoginRequest request){
        User User=LoginRequest.Builder()
                .Username(request.Username())
        .password(request.password());

        if(userRepository.existsByEmail(request.Username()&&)){

        }




    }
}
