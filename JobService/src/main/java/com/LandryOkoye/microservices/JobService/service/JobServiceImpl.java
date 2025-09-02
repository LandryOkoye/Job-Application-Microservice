package com.LandryOkoye.microservices.JobService.service;

import com.LandryOkoye.microservices.JobService.dto.CreateJobRequest;
import com.LandryOkoye.microservices.JobService.dto.JobDto;
import com.LandryOkoye.microservices.JobService.dto.UpdateJobRequest;
import com.LandryOkoye.microservices.JobService.exception.ResourceNotFoundException;
import com.LandryOkoye.microservices.JobService.model.Job;
import com.LandryOkoye.microservices.JobService.repository.JobRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService{

    private static final Logger log = LoggerFactory.getLogger(JobServiceImpl.class);
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }


    public JobDto changeToDto(Job job){
        JobDto jobDto = modelMapper.map(job, JobDto.class);  // To make use of the model mapper both classes has to have a no-args constructor
        return jobDto;
    }

    @Override
    public JobDto createJob(CreateJobRequest request) {
        Job job = new Job();
        job.setTitle(request.title());
        job.setDescription(request.description());
        job.setMinSalary(request.minSalary());
        job.setMaxSalary(request.maxSalary());
        job.setLocation(request.location());

        jobRepository.save(job);
        return changeToDto(job);
    }

    @Override
    public JobDto getJobById(Long JobId) {
        Optional<Job> job = jobRepository.findById(JobId);
        return changeToDto(job.get());
    }

    @Override
    public JobDto updateJob(Long jobId, UpdateJobRequest request) {
        Optional<Job> job = Optional.ofNullable(jobRepository.findById(jobId).map(e -> updateExistingJob(e, request))
                .map(jobRepository::save)
                .orElseThrow(() -> new ResourceNotFoundException("job not found")));
        return changeToDto(job.get());
    }
    private Job updateExistingJob(Job job, UpdateJobRequest request) {
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setMinSalary(request.getMinSalary());
        job.setMinSalary(request.getMaxSalary());
        job.setLocation(request.getLocation());
        return job;
    }

    @Override
    public void deleteJob(Long jobId) {

    }
}
