package com.jeevan.JobPortalMini.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeevan.JobPortalMini.Model.Application;
import com.jeevan.JobPortalMini.Model.Job;
import com.jeevan.JobPortalMini.Model.Role;
import com.jeevan.JobPortalMini.Model.User;
import com.jeevan.JobPortalMini.Repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private UserService userService;

  

    @Autowired
    private JobService jobService;
    @Autowired
    private ApplicationRepository applicationRepository;
    
    public Application applyToJob(Long jobid,String email,String resumeUrl ){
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
        return applicationRepository.save(application);
    }
    public List<Application> getApplicationsByJobSeeker(String email){
        User user =userService.getUserByEmail(email);
        if(user.getRole()!=Role.JOB_SEEKER){
            throw new RuntimeException(" ACCESS DENIED");

        }
        return applicationRepository.findByJobSeeker(user);

    }
    public List<Application> getApplicationsForJob(String email,Long jobId){
        User user =userService.getUserByEmail(email);
        if(user.getRole()!=Role.EMPLOYER){
            throw new RuntimeException(" ACCESS DENIED");
        }
        Job job=jobService.getJobById(jobId);
        if(job.getEmployer().getId()!=user.getId()){
            throw new RuntimeException(" ACCESS DENIED");

        }
        return applicationRepository.findByJob(job);

    }

}
