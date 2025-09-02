package com.LandryOkoye.microservices.JobService.dto;

import jakarta.annotation.Nullable;

public class UpdateJobRequest {
    @Nullable
    String title;
    @Nullable
    String description;
    @Nullable
    String minSalary;
    @Nullable
    String maxSalary;
    @Nullable
    String location;

    public UpdateJobRequest() {
    }

    public UpdateJobRequest(@Nullable String title, @Nullable String description, @Nullable String minSalary, @Nullable String maxSalary, @Nullable String location) {
        this.title = title;
        this.description = description;
        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
        this.location = location;
    }

    public UpdateJobRequest(String title, String description) {
    }

    @Nullable
    public String getTitle() {
        return title;
    }

    public void setTitle(@Nullable String title) {
        this.title = title;
    }

    @Nullable
    public String getDescription() {
        return description;
    }

    public void setDescription(@Nullable String description) {
        this.description = description;
    }

    @Nullable
    public String getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(@Nullable String minSalary) {
        this.minSalary = minSalary;
    }

    @Nullable
    public String getMaxSalary() {
        return maxSalary;
    }

    public void setMaxSalary(@Nullable String maxSalary) {
        this.maxSalary = maxSalary;
    }

    @Nullable
    public String getLocation() {
        return location;
    }

    public void setLocation(@Nullable String location) {
        this.location = location;
    }
}
