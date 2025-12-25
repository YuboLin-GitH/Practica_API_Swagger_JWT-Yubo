package com.yubo.practica_api_swagger_jwtyubo.service;



import com.yubo.practica_api_swagger_jwtyubo.dto.User;
import com.yubo.practica_api_swagger_jwtyubo.repository.UserRepository;

import org.springframework.stereotype.Service;


@Service
public class UserServices {
    private final UserRepository userRepository;

    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String username, String password) {
        return userRepository.findByCredentials(username, password);
    }


    public User saveUser (User user) {
        return userRepository.save(user);
    }
}
