package com.jeevan.JobPortalMini.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jeevan.JobPortalMini.Model.Application;
import com.jeevan.JobPortalMini.Model.Job;
import com.jeevan.JobPortalMini.Model.User;

public interface ApplicationRepository extends JpaRepository<Application,Integer> {
    Boolean existsByJobAndJobSeeker(Job job,User user );
    List<Application> findByJob(Job job);
    List<Application> findByJobSeeker(User user);
    void deleteByJobId(Long jobId);
    
}

