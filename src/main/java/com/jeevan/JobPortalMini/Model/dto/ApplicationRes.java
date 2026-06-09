package com.jeevan.JobPortalMini.Model.dto;

import java.time.LocalDateTime;

public record ApplicationRes(Long id,String jobTitle,String applicanName,String resumeUrl,LocalDateTime appliedAt) {
} 