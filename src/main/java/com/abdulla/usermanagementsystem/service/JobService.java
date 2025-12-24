package com.abdulla.usermanagementsystem.service;

import com.abdulla.usermanagementsystem.model.Job;
import com.abdulla.usermanagementsystem.model.User;
import com.abdulla.usermanagementsystem.repository.JobRepository;
import com.abdulla.usermanagementsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepo;
    private final UserRepository userRepo;

    public JobService(JobRepository jobRepo, UserRepository userRepo) {
        this.jobRepo = jobRepo;
        this.userRepo = userRepo;
    }

    public Job addJob(Job job, String email) {
        User user = userRepo.findByEmail(email);
        job.setUser(user);
        return jobRepo.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }
}

