package com.abdulla.usermanagementsystem.controller;

import com.abdulla.usermanagementsystem.model.Job;
import com.abdulla.usermanagementsystem.service.JobService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    // Add Job (Protected)
    @PostMapping
    public Job addJob(@RequestBody Job job, Authentication auth) {
        String email = auth.getName();
        return service.addJob(job, email);
    }

    // Get All Jobs (Protected)
    @GetMapping
    public List<Job> getAllJobs() {
        return service.getAllJobs();
    }
}

