package com.jeevan.JobPortalMini.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jeevan.JobPortalMini.Model.Company;
import com.jeevan.JobPortalMini.Model.Job;
import com.jeevan.JobPortalMini.Service.JobService;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public ResponseEntity<Job> createJob(
            @RequestBody Job job,
            @RequestParam String email) {

        Job savedJob = jobService.createJob(job, email);
        return ResponseEntity.ok(savedJob);
    }

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @GetMapping("/employer")
    public ResponseEntity<List<Job>> getJobsByEmployer(
            @RequestParam String email) {

        return ResponseEntity.ok(jobService.getJobsByEmployer(email));
    }

    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<Job>> getJobsByCompany(
            @PathVariable Long companyId) {

        Company company = new Company();
        company.setId(companyId);

        return ResponseEntity.ok(jobService.getJobsByCompany(company));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(
            @PathVariable Long id,
            @RequestParam String email) {

        jobService.deleteJob(email, id);
        return ResponseEntity.ok("Job deleted successfully");
    }
}
