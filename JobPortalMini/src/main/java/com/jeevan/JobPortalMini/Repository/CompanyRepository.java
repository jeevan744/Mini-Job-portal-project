package com.jeevan.JobPortalMini.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jeevan.JobPortalMini.Model.Company;

public interface CompanyRepository extends JpaRepository<Company,Integer> {

    Optional<Company> findById(Long id);
    
}
