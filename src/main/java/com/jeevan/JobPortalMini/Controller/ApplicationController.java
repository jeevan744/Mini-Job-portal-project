package com.jeevan.JobPortalMini.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jeevan.JobPortalMini.Model.Application;
import com.jeevan.JobPortalMini.Model.dto.ApplicationRes;
import com.jeevan.JobPortalMini.Model.dto.ResumeUrl;
import com.jeevan.JobPortalMini.Service.ApplicationService;

@RestController
public class ApplicationController {
    
    @Autowired
    private ApplicationService service;

    @PostMapping("/applications/{jobId}")
    public ApplicationRes applyTojob(@PathVariable Long jobId,@RequestBody ResumeUrl url  ){
        return service.applyToJob(jobId, url.url());
    }

    @GetMapping("/applications/me")
    public List<ApplicationRes> getMyapplications(){
        return service.getApplicationsByJobSeeker();
    }
     @GetMapping("/applications/job/{jobid}")
    public List<ApplicationRes> getAllapplications(@PathVariable Long jobid){
        return service.getApplicationsForJob(jobid);
    }

    
}
