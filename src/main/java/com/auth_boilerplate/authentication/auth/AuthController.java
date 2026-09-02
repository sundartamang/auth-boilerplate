package com.auth_boilerplate.authentication.auth;

import com.auth_boilerplate.authentication.payloads.JwtAuthRequest;
import com.auth_boilerplate.authentication.payloads.JwtAuthResponse;
import com.auth_boilerplate.authentication.user.facade.UserFacade;
import com.auth_boilerplate.authentication.user.model.dto.UsersDTO;
import com.auth_boilerplate.common.BaseResponse;
import com.auth_boilerplate.common.ResponseBuilder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Auth controller — handles authentication-related endpoints.
 *
 * <p>Responsibilities of this layer:
 * <ul>
 *   <li>HTTP mapping (@RequestMapping, @PostMapping, etc.)</li>
 *   <li>Deserializing the request body and triggering Bean Validation (@Valid)</li>
 *   <li>Delegating all logic to the {@link UserFacade}</li>
 *   <li>Wrapping the facade response in a {@link ResponseEntity} via {@link ResponseBuilder}</li>
 * </ul>
 * No business logic, no logging, no validation lives here.
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserFacade userFacade;

    /**
     * Authenticates a user and generates a JWT.
     *
     * @param request the login credentials
     * @return 200 OK with the JWT token and user info wrapped in {@link BaseResponse}
     */
    @PostMapping("/login")
    public ResponseEntity<BaseResponse<JwtAuthResponse>> loginUser(@Valid @RequestBody JwtAuthRequest request) {
        return ResponseBuilder.build(userFacade.loginUser(request));
    }

    /**
     * Registers a new user account.
     *
     * @param userDto the registration payload — validated by Bean Validation
     * @return 201 Created with the saved user data wrapped in {@link BaseResponse}
     */
    @PostMapping("/register")
    public ResponseEntity<BaseResponse<UsersDTO>> registerUser(@Valid @RequestBody UsersDTO userDto) {
        return ResponseBuilder.build(userFacade.registerNewUser(userDto));
    }
}