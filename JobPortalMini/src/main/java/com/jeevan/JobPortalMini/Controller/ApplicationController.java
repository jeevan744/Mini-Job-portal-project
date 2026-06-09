package com.jeevan.JobPortalMini.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jeevan.JobPortalMini.Model.Application;
import com.jeevan.JobPortalMini.Model.dto.ResumeUrl;
import com.jeevan.JobPortalMini.Service.ApplicationService;

@RestController
public class ApplicationController {
    
    @Autowired
    private ApplicationService service;

    @PostMapping("/applications/{jobId}")
    public Application applyTojob(@PathVariable Long jobId,@RequestBody ResumeUrl url  ,String email){
        return service.applyToJob(jobId, email, url.url());
    }

    @GetMapping("/applications/me")
    public List<Application> getMyapplications(String email){
        return service.getApplicationsByJobSeeker(email);
    }
     @GetMapping("/applications/job/{jobid}")
    public List<Application> getAllapplications(String email,@PathVariable Long jobid){
        return service.getApplicationsForJob(email,jobid);
    }

    
}
