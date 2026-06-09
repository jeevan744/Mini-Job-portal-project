package com.jeevan.JobPortalMini.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jeevan.JobPortalMini.Model.Company;
import com.jeevan.JobPortalMini.Model.Job;
import com.jeevan.JobPortalMini.Model.User;

public interface JobRepository extends JpaRepository<Job,Long> {
    List<Job> findByEmployer(User employer);
    List<Job> findByCompany(Company company);
    
}
