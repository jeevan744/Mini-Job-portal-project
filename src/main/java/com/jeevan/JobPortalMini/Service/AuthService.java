package com.jeevan.JobPortalMini.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.jeevan.JobPortalMini.Model.Role;
import com.jeevan.JobPortalMini.Model.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class AuthService {
    private static final String SECRET_KEY =
            "Q2hhbmdlVGhpc1RvQVNlY3VyZTI1NkJpdFNlY3JldEtleQ==";

    private final Key key;

    public AuthService() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        this.key = Keys.hmacShaKeyFor(keyBytes);
    }
    @Autowired
    private UserService service;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public String login(String email, String rawPassword){
        
        
        User dbuser=service.getUserByEmail(email);
        
        if(!passwordEncoder.matches(rawPassword, dbuser.getPassword())){
            throw new RuntimeException("INVALID CREDENTIALS");
        }
        Role role=dbuser.getRole();

        return generateToken(email, role);
        
    }
    public String generateToken(String email,Role role){
        return Jwts.builder().
                  setClaims(new HashMap<>()).
                  setSubject(email).
                  claim("role",role.name()).
                  setIssuedAt(new java.util.Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 3)).
                signWith(key,SignatureAlgorithm.HS256).compact();
        
    }
    
}
