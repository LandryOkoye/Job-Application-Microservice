package com.LandryOkoye.microservices.CompanyService.service;

import com.LandryOkoye.microservices.CompanyService.dto.CompanyDto;
import com.LandryOkoye.microservices.CompanyService.dto.CreateCompanyRequest;
import com.LandryOkoye.microservices.CompanyService.dto.UpdateCompanyRequest;
import com.LandryOkoye.microservices.CompanyService.model.Company;

import java.util.List;

public interface CompanyService {
    CompanyDto createCompany(CreateCompanyRequest request);
    List<CompanyDto> getAllCompany();
    CompanyDto getCompanyById(Long company_id);

    Company getCompanyEntityById(Long company_id);

    void updateCompany(Long company_id, UpdateCompanyRequest request);
    void deleteCompany(Long company_id);
}
