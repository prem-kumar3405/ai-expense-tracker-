package com.example.backend.service;

import com.example.backend.dto.LoginRequest;
import com.example.backend.dto.RegisterRequest;
import com.example.backend.entity.User;
import com.example.backend.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepo repository;
    public String register(RegisterRequest request)
    {
        User exisuser = repository.findByEmail(request.getEmail());
        if(exisuser!=null)
        {
            return "Email Already exists";
        }
        User user = new User();
        user.setName(request.getName());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());

        repository.save(user);
        return "User Registered successfully";
    }
    public String login(LoginRequest request)
    {
        User user = repository.findByEmail(request.getEmail());
        if(user==null)
        {
            return "user not found";
        }
        if(!user.getPassword().equals(request.getPassword()))
        {
            return "Invalid password";
        }
        return "Login successfully";
    }

}
