package com.jeevan.JobPortalMini.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeevan.JobPortalMini.Model.User;
import com.jeevan.JobPortalMini.Model.dto.AssignCompanyRequest;
import com.jeevan.JobPortalMini.Model.dto.UserRes;
import com.jeevan.JobPortalMini.Service.JobService;
import com.jeevan.JobPortalMini.Service.UserService;

@RestController

@RequestMapping("/admin")
public class AdminController {
  @Autowired
  private UserService service;
  @Autowired 
  private JobService service2;

  @GetMapping()
  public List<UserRes> getAllUsers(){
    return service.getAllUsers();
  }
  @GetMapping("/employers/unassigned")
    public List<UserRes> getUnassignedEmployers() {
        return service.getUnassignedEmployers();
    }

    @PutMapping("/users/{userId}/company")
    public ResponseEntity<?> assignCompany(
            @PathVariable Long userId,
            @RequestBody AssignCompanyRequest request) {

        service.assignCompany(userId, request.companyId());
        return ResponseEntity.ok("Company assigned successfully");
    }
  @DeleteMapping("/{jobId}")
  public String fireEmployer(@PathVariable Long jobId){
    service2.deleteJob( jobId);
    return "deleted Succesfully";
  }
}
