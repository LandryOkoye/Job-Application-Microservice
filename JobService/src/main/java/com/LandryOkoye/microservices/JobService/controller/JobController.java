package com.LandryOkoye.microservices.JobService.controller;

import com.LandryOkoye.microservices.JobService.dto.ApiResponse;
import com.LandryOkoye.microservices.JobService.dto.CreateJobRequest;
import com.LandryOkoye.microservices.JobService.dto.JobDto;
import com.LandryOkoye.microservices.JobService.dto.UpdateJobRequest;
import com.LandryOkoye.microservices.JobService.repository.JobRepository;
import com.LandryOkoye.microservices.JobService.service.JobService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllJobs(){
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @PostMapping("/create")
    public ResponseEntity<?> createJob(@RequestBody CreateJobRequest request){
        try {
            var job = jobService.createJob(request);
            return ResponseEntity.status(OK).body(new ApiResponse("Job created successfully", job));
        } catch (Exception e) {
            return ResponseEntity.status(BAD_REQUEST).body(new ApiResponse(BAD_REQUEST));
        }
    }

    @PutMapping("update/{job_id}")
    public ResponseEntity<?> updateJob(@PathVariable Long job_id, @RequestBody UpdateJobRequest request){
        try {
            JobDto job = jobService.updateJob(job_id, request);
            return ResponseEntity.ok(new ApiResponse("Success"));
        } catch (Exception e) {
            return ResponseEntity.status(EXPECTATION_FAILED).body(new ApiResponse(EXPECTATION_FAILED));
        }
    }

    @GetMapping("/get/{job_id}")
    public ResponseEntity<?> getJobById(@PathVariable Long job_id){
        try {
            JobDto job = jobService.getJobById(job_id);
            return ResponseEntity.ok(new ApiResponse("Success", job));
        } catch (Exception e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(NOT_FOUND));
        }
    }



    @DeleteMapping("delete/{job_id}")
    public ResponseEntity<?> deleteJob(@PathVariable Long job_id){
        return null;
    }

}
