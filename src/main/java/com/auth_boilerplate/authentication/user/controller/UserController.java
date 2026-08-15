package com.auth_boilerplate.authentication.user.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user/")
public class UserController {

    @GetMapping("/")
    public String Greeting(HttpServletRequest request){
        return "Welcome to spring boot " + request.getRequestId();
    }
}
