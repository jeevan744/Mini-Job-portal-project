package com.jeevan.JobPortalMini.Model.dto;

import com.jeevan.JobPortalMini.Model.Role;

public record UserRes(Long id,String username,String email,Role role,String cname) {
} 
