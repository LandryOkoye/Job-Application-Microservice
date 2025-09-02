package com.LandryOkoye.microservices.CompanyService.dto;

public class CompanyDto {
    String name;
    String location;
    String description;

    public CompanyDto(String name, String location, String description) {
        this.name = name;
        this.location = location;
        this.description = description;
    }

    public CompanyDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
