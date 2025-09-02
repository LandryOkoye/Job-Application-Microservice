package com.LandryOkoye.microservices.CompanyService.dto;

import org.springframework.lang.NonNull;

public record CreateCompanyRequest(
        @NonNull
        String name,
        @NonNull
        String description,
        @NonNull
        String location
        ) {
}
