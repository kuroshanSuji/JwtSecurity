package com.example.JwtSecurity.controller;

import com.example.JwtSecurity.User;
import com.example.JwtSecurity.configuration.JwtUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtility jwtUtility;


    @GetMapping("/register")
    public String getJwtCode(@RequestParam String username,@RequestParam String password)
    {
        try {
            Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        } catch (AuthenticationException e) {
            throw new RuntimeException(e);
        }
        String accessToken=jwtUtility.generateJwtToken(username,1000*60*60L);
        String refreshToken=jwtUtility.generateJwtToken(username,1000*60*60*24L);
        return accessToken+" "+refreshToken;
    }

    @GetMapping("/home")
    public String home()
    {
        return "hello";
    }
}
