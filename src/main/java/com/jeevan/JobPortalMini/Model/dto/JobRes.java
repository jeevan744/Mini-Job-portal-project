package com.jeevan.JobPortalMini.Model.dto;

import java.time.LocalDateTime;

public record JobRes(Long id,String title,String desc,Double salary,String ename,String cname,LocalDateTime createdAt) {
    
}
