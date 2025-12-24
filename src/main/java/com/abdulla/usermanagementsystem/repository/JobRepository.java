package com.abdulla.usermanagementsystem.repository;

import com.abdulla.usermanagementsystem.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}

