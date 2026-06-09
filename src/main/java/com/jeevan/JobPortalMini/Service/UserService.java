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
import com.jeevan.JobPortalMini.Model.dto.UserReg;
import com.jeevan.JobPortalMini.Model.dto.UserRes;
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

    public UserRes registerUser(UserReg request){
        Role role=request.role();
        if (role == null) {
    throw new RuntimeException("Role is required");
}

        
        if (userRepo.existsByEmail(request.email())){
            throw new RuntimeException("email must be unique");
        }
        else if (userRepo.existsByUsername(request.username())){
            throw new RuntimeException("username must be unique");
        }
        
        User user = new User();
    user.setUsername(request.username());
    user.setEmail(request.email());
    user.setPassword(passwordEncoder.encode(request.password()));
    user.setRole(request.role());
    user.setCompany(null);


        User suser=userRepo.save(user);
        return mapUser(suser);
    }
    public List<UserRes> getUnassignedEmployers() {
 List<User> users=userRepo.findByRoleAndCompanyIsNull(Role.EMPLOYER);
return users.stream().map(this::mapUser).toList();

}
public void assignCompany(Long userId, Long companyId) {

    User user = userRepo.findById(userId)
        .orElseThrow(() -> new RuntimeException("User not found"));

    if (user.getRole() != Role.EMPLOYER) {
        throw new RuntimeException("Only employers can be assigned");
    }

    Company company = companyRepository.findById(companyId)
        .orElseThrow(() -> new RuntimeException("Company not found"));

    user.setCompany(company);
    userRepo.save(user);
}


    public UserRes getUserByUsername(String username){
       User user= userRepo.findByUsername(username).orElseThrow(()-> new RuntimeException("User not found"));
       return mapUser(user);

    }
    public UserRes getUserById(Long id){
        User user= userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        return mapUser(user);
    }
    public User getUserByEmail(String email){
       return userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
      
    }
    
    public List<UserRes> getAllUsers(){
        List<User> users= userRepo.findAll();
        return users.stream().map(this::mapUser).toList();
    }
    private UserRes mapUser(User user){
        return new UserRes(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getRole(),
            user.getCompany() != null ? user.getCompany().getName() : null
            
        );
    }

}
