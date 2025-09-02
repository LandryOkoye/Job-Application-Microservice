package com.LandryOkoye.microservices.CompanyService.dto;

import org.springframework.lang.Nullable;

public record UpdateCompanyRequest(
        @Nullable // This annotation indicates that th fild can null
        String name,
        @Nullable
        String description
) {
}
