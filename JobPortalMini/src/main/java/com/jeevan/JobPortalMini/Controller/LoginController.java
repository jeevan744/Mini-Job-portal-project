package com.jeevan.JobPortalMini.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeevan.JobPortalMini.Model.dto.UserReq;
import com.jeevan.JobPortalMini.Service.AuthService;

@RestController
@RequestMapping("/auth")
public class LoginController {
    @Autowired 
    private AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserReq user){
        String token= authService.login(user.email(),user.password());
        return  ResponseEntity.ok(token);
    }
    
}
