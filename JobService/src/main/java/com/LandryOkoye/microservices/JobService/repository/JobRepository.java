package com.LandryOkoye.microservices.JobService.repository;

import com.LandryOkoye.microservices.JobService.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}
