package com.jeevan.JobPortalMini.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jeevan.JobPortalMini.Model.Role;
import com.jeevan.JobPortalMini.Model.User;

public interface UserRepository extends JpaRepository<User,Long>{
  Optional<User> findByUsername(String username);
  Optional<User> findByEmail(String email);
  boolean existsByEmail(String email);
  boolean existsByUsername(String username);

  List<User> findByRoleAndCompanyIsNull(Role role);
}
