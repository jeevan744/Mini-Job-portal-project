package com.jeevan.JobPortalMini.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeevan.JobPortalMini.Model.Company;
import com.jeevan.JobPortalMini.Model.Job;
import com.jeevan.JobPortalMini.Model.Role;
import com.jeevan.JobPortalMini.Model.User;
import com.jeevan.JobPortalMini.Repository.JobRepository;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepo;
    @Autowired
    private UserService userService;
    public Job createJob(Job job,String email){
        User user =userService.getUserByEmail(email);
        Role role= user.getRole();
        if(role!=Role.EMPLOYER){
            throw new RuntimeException("YOU R NOT WORTHY");
        }
        Company company=user.getCompany();
        if(company==null){
            throw new RuntimeException("A JOB MUST BELONG TO A COMPANY");
        }
        job.setCompany(company);
        job.setEmployer(user);
        return jobRepo.save(job);
        
    }
    public List<Job> getAllJobs(){
       return jobRepo.findAll();
    }
    public Job getJobById(Long id){
        return jobRepo.findById(id).orElseThrow(()->new RuntimeException("invalid id"));
    }
    public List<Job> getJobsByEmployer(String email){
        User user = userService.getUserByEmail(email);
        if(user.getRole()==Role.EMPLOYER){
      return jobRepo.findByEmployer(user);
        }
        else{
            throw new RuntimeException("YOU R NOT WORTHY");

        }
    }
    public List<Job> getJobsByCompany(Company company){
       
        
        return jobRepo.findByCompany(company);

    }
    public void deleteJob(String email,Long id){
        User user = userService.getUserByEmail(email);
        if(user.getRole()!=Role.ADMIN){
            throw new RuntimeException("U R NOT WORTHY");
        } 
        jobRepo.deleteById(id);
        System.out.println("job deleted Successfully");

    }
    
}
