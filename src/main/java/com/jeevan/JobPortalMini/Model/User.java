package com.jeevan.JobPortalMini.Model;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name="users")
public class User {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private long id;
   @Column(unique = true,nullable = false)
   private String username;
   @Column(unique = true,nullable = false)
   private String email;
   @Column(nullable = false)
   private String password;
   @Enumerated(EnumType.STRING)
   @Column(nullable = false)
   private Role role;
   @ManyToOne
   @JoinColumn(name="company_id")
   private Company company;
   @CreationTimestamp
   private LocalDateTime createdAt= LocalDateTime.now();
    
}
