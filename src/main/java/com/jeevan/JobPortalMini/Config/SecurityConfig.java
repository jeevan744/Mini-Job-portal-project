package com.jeevan.JobPortalMini.Config;

import java.net.http.HttpRequest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter){
        this.jwtFilter=jwtFilter;

    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(auth->auth.requestMatchers("/auth/register").permitAll().requestMatchers("/auth/login").permitAll().requestMatchers("/auth/**").permitAll()
        .requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN")
        .requestMatchers(HttpMethod.POST,"/jobs").hasAuthority("ROLE_EMPLOYER")
        .requestMatchers("/jobs/employer").hasAuthority("ROLE_EMPLOYER").requestMatchers("/applications/job/**").hasAuthority("ROLE_EMPLOYER")
        .requestMatchers(HttpMethod.POST, "/applications/**").hasAuthority("ROLE_JOB_SEEKER")
        .requestMatchers("/applications/me").hasAuthority("ROLE_JOB_SEEKER")
        .requestMatchers(HttpMethod.GET, "/jobs/**").permitAll()
        

        .anyRequest().authenticated())
        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    
      http.csrf(csrf->csrf.disable());
      
      http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        return http.build();
    }
     @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    
}
