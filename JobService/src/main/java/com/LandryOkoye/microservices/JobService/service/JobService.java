package com.LandryOkoye.microservices.JobService.service;

import com.LandryOkoye.microservices.JobService.dto.CreateJobRequest;
import com.LandryOkoye.microservices.JobService.dto.JobDto;
import com.LandryOkoye.microservices.JobService.dto.UpdateJobRequest;
import com.LandryOkoye.microservices.JobService.model.Job;

import java.util.List;

public interface JobService {
    List<Job> getAllJobs();
    JobDto createJob(CreateJobRequest request);
    JobDto getJobById(Long JobId);
    JobDto updateJob(Long jobId, UpdateJobRequest request);
    void deleteJob(Long jobId);
}
