package com.jeevan.JobPortalMini.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.jeevan.JobPortalMini.Model.Company;
import com.jeevan.JobPortalMini.Model.Role;
import com.jeevan.JobPortalMini.Model.User;
import com.jeevan.JobPortalMini.Repository.CompanyRepository;
import com.jeevan.JobPortalMini.Repository.UserRepository;

import jakarta.persistence.EnumType;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;
    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    public User registerUser(User user){
        Role role=user.getRole();
        if (role == null) {
    throw new RuntimeException("Role is required");
}

        
        if (userRepo.existsByEmail(user.getEmail())){
            throw new RuntimeException("email must be unique");
        }
        else if (userRepo.existsByUsername(user.getUsername())){
            throw new RuntimeException("username must be unique");
        }
        if(role==Role.JOB_SEEKER){
            if(user.getCompany()!=null){
                throw new RuntimeException("JOb seeker should not belong to a company");
            }
            
        }
        else if(role== Role.EMPLOYER){
            if(user.getCompany()!=null){
                Long id=user.getCompany().getId();
                Company company=companyRepository.findById(id).orElseThrow(()->new RuntimeException("not found"));
                user.setCompany(company);
            }
            else{
                throw new RuntimeException("employer must belong to a company");
            }
        }
        else if (role==Role.ADMIN){
            if(user.getCompany()!=null){
                throw new RuntimeException("Admin should not belong to a company");

            }
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));


        return userRepo.save(user);
    }


    public User getUserByUsername(String username){
        return userRepo.findByUsername(username).orElseThrow(()-> new RuntimeException("User not found"));

    }
    public User getUserById(Long id){
        return userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
    }
    public User getUserByEmail(String email){
       return userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
    }
    
    public List<User> getAllUsers(){
        return userRepo.findAll();
    }

}
