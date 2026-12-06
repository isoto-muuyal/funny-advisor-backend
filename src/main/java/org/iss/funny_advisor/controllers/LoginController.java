package org.iss.funny_advisor.controllers;

import org.iss.funny_advisor.requests.LoginRequest;
import org.iss.funny_advisor.requests.SignupRequest;
import org.iss.funny_advisor.responses.LoginResponse;
import org.iss.funny_advisor.responses.SignupResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api")
public class LoginController {

    @PostMapping("/signup")
    public SignupResponse signup(@RequestBody SignupRequest signupRequest) {
        return new SignupResponse("OK", "Welcome!");
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
        return new LoginResponse("OK", "fake-jwt-token");
    }

}
