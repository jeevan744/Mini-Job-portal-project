package com.jeevan.JobPortalMini.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeevan.JobPortalMini.Model.dto.UserReg;
import com.jeevan.JobPortalMini.Model.dto.UserReq;
import com.jeevan.JobPortalMini.Service.AuthService;
import com.jeevan.JobPortalMini.Service.UserService;

@RestController
@RequestMapping("/auth")
public class LoginController {
    @Autowired 
    private AuthService authService;
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserReq user){
        String token= authService.login(user.email(),user.password());
        return  ResponseEntity.ok(token);
    }
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserReg reg ){
        userService.registerUser(reg);
        return ResponseEntity.ok("registration success");
    }  
}
