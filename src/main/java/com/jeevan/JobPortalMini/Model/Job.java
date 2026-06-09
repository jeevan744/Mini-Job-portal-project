package com.jeevan.JobPortalMini.Model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    private String description;
    private Double salary;
     @ManyToOne
    @JoinColumn(name = "employer_id", nullable = false)
    private User employer;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    @CreationTimestamp
     private LocalDateTime createdAt=LocalDateTime.now();
    
}
