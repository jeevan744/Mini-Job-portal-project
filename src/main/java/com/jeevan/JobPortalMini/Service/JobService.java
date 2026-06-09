package com.jeevan.JobPortalMini.Service;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeevan.JobPortalMini.Model.Company;
import com.jeevan.JobPortalMini.Model.Job;
import com.jeevan.JobPortalMini.Model.Role;
import com.jeevan.JobPortalMini.Model.User;
import com.jeevan.JobPortalMini.Model.dto.JobRes;
import com.jeevan.JobPortalMini.Repository.ApplicationRepository;
import com.jeevan.JobPortalMini.Repository.JobRepository;

@Service
@Transactional
public class JobService {
    
    @Autowired
    private JobRepository jobRepo;
    @Autowired 
    private ApplicationRepository appRepo;
    @Autowired
    private UserService userService;
    public JobRes createJob(Job job){
         Authentication authentication =
        SecurityContextHolder.getContext().getAuthentication();
    String email=authentication.getName();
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
        
        Job sjob= jobRepo.save(job);
        return mapDto(sjob);
        
    }
    public List<JobRes> getAllJobs(){
       List<Job> jobs= jobRepo.findAll();
       return jobs.stream().map(this::mapDto).toList();

    }
    public Job getJobById(Long id){
       return jobRepo.findById(id).orElseThrow(()->new RuntimeException("invalid id"));
       
    }
    public List<JobRes> getJobsByEmployer(){
         Authentication authentication =
        SecurityContextHolder.getContext().getAuthentication();
    String email=authentication.getName();
        User user = userService.getUserByEmail(email);
        if(user.getRole()==Role.EMPLOYER){
      List<Job> jobs= jobRepo.findByEmployer(user);
      return jobs.stream().map(this::mapDto).toList();
        }
        else{
            throw new RuntimeException("YOU R NOT WORTHY");

        }
    }
    public List<JobRes> getJobsByCompany(Company company){
       
        
       List<Job> jobs= jobRepo.findByCompany(company);
       return jobs.stream().map(this::mapDto).toList();


    }
    private JobRes mapDto(Job job){
        return  new JobRes(
            job.getId(),
            job.getTitle(),
            job.getDescription(),
            job.getSalary(),
            job.getEmployer().getUsername(),
            job.getCompany().getName(),
            job.getCreatedAt()


        );
    }
    public void deleteJob(Long id){
         Authentication authentication =
        SecurityContextHolder.getContext().getAuthentication();
    String email=authentication.getName();
        User user = userService.getUserByEmail(email);
        if(user.getRole()!=Role.ADMIN){
            throw new RuntimeException("U R NOT WORTHY");
        } 
       
        appRepo.deleteByJobId(id);
        jobRepo.deleteById(id);
        System.out.println("job deleted Successfully");

    }
    
}
