package com.LandryOkoye.microservices.JobService.dto;

public record CreateJobRequest(
        String title,
        String description,
        String minSalary,
        String maxSalary,
        String location
) {
}
