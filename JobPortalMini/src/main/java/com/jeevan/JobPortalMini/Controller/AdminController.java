package com.jeevan.JobPortalMini.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jeevan.JobPortalMini.Model.User;
import com.jeevan.JobPortalMini.Service.JobService;
import com.jeevan.JobPortalMini.Service.UserService;

@RestController
public class AdminController {
  @Autowired
  private UserService service;
  @Autowired 
  private JobService service2;

  @GetMapping("/admin")
  public List<User> getAllUsers(){
    return service.getAllUsers();
  }

  @DeleteMapping("/admin/{jobId}")
  public String fireEmployer(@RequestBody SecurityContex,@PathVariable Long jobId){
    service2.deleteJob(email, jobId);
    return "deleted Succesfully";
  }
}
