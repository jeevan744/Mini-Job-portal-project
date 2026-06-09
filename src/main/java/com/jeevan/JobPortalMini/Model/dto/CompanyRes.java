package com.jeevan.JobPortalMini.Model.dto;

import java.time.LocalDateTime;

public record CompanyRes(Long id,String name,String location,String desc,LocalDateTime createdAt) {
} 
