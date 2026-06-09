package com.jeevan.JobPortalMini.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.jeevan.JobPortalMini.Model.Application;
import com.jeevan.JobPortalMini.Model.Job;
import com.jeevan.JobPortalMini.Model.Role;
import com.jeevan.JobPortalMini.Model.User;
import com.jeevan.JobPortalMini.Model.dto.ApplicationRes;
import com.jeevan.JobPortalMini.Model.dto.JobRes;
import com.jeevan.JobPortalMini.Model.dto.UserRes;
import com.jeevan.JobPortalMini.Repository.ApplicationRepository;

@Service
public class ApplicationService {
   

    @Autowired
    private UserService userService;

  

    @Autowired
    private JobService jobService;
    @Autowired
    private ApplicationRepository applicationRepository;
    
    public ApplicationRes applyToJob(Long jobid,String resumeUrl ){
         Authentication authentication =
        SecurityContextHolder.getContext().getAuthentication();
    String email=authentication.getName();
        User user=userService.getUserByEmail(email);
        if(user.getRole()!=Role.JOB_SEEKER){
            throw new RuntimeException("ACCESS DENIED");
        }
        Job job=jobService.getJobById(jobid);
        if(applicationRepository.existsByJobAndJobSeeker(job, user)){
            throw new RuntimeException("application already exists");
        }
        Application application=new Application();
        application.setAppliedAt(LocalDateTime.now());
        application.setResumeUrl(resumeUrl);
        application.setJob(job);
        application.setJobSeeker(user);
        Application app= applicationRepository.save(application);
        return mapApp(app);
    }
    public List<ApplicationRes> getApplicationsByJobSeeker(){
         Authentication authentication =
        SecurityContextHolder.getContext().getAuthentication();
    String email=authentication.getName();
        User user =userService.getUserByEmail(email);
        if(user.getRole()!=Role.JOB_SEEKER){
            throw new RuntimeException(" ACCESS DENIED");

        }
        List<Application> app= applicationRepository.findByJobSeeker(user);
        return app.stream().map(this::mapApp).toList();

    }
    public List<ApplicationRes> getApplicationsForJob(Long jobId){
         Authentication authentication =
        SecurityContextHolder.getContext().getAuthentication();
    String email=authentication.getName();
        User user =userService.getUserByEmail(email);
        if(user.getRole()!=Role.EMPLOYER){
            throw new RuntimeException(" ACCESS DENIED");
        }
        Job job=jobService.getJobById(jobId);
        if(job.getEmployer().getId()!=user.getId()){
            throw new RuntimeException(" ACCESS DENIED");

        }
        
        List<Application> app=applicationRepository.findByJob(job);
        return app.stream().map(this::mapApp).toList();

    }
    private ApplicationRes mapApp(Application app){
        return new ApplicationRes(
            app.getId(),
            app.getJob().getTitle(),
            app.getJobSeeker().getUsername(),
            app.getResumeUrl(),
            app.getAppliedAt()

        );
    }

}
