package com.jeevan.JobPortalMini.Model.dto;

import com.jeevan.JobPortalMini.Model.Role;

public record UserReg(String username,
    String email,
    String password,
    Role role
   ) {
    
}
