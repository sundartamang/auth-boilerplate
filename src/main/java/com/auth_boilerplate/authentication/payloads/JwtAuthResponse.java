package com.auth_boilerplate.authentication.payloads;


import com.auth_boilerplate.authentication.user.model.dto.UsersDTO;
import lombok.Data;

@Data
public class JwtAuthResponse {
    private String token;
    private UsersDTO usersDTO;
}