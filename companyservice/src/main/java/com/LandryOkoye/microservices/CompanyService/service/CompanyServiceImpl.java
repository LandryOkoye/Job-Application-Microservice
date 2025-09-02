package com.LandryOkoye.microservices.CompanyService.service;

import com.LandryOkoye.microservices.CompanyService.dto.CompanyDto;
import com.LandryOkoye.microservices.CompanyService.dto.CreateCompanyRequest;
import com.LandryOkoye.microservices.CompanyService.dto.UpdateCompanyRequest;
import com.LandryOkoye.microservices.CompanyService.exception.ResourceNotFoundException;
import com.LandryOkoye.microservices.CompanyService.model.Company;
import com.LandryOkoye.microservices.CompanyService.repository.CompanyRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {
    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
    private ModelMapper modelMapper;

    public CompanyDto changeToDto(Company company){
        return modelMapper.map(company, CompanyDto.class);
    }

    @Override
    public CompanyDto createCompany(CreateCompanyRequest request) {
        Company company = new Company();
        company.setName(request.name());
        company.setDescription(request.description());
        company.setLocation(request.location());

        return changeToDto(companyRepository.save(company));
    }

    @Override
    public List<CompanyDto> getAllCompany() {
        return companyRepository.findAll().stream().map(this::changeToDto).toList();
    }

    @Override
    public CompanyDto getCompanyById(Long company_id) {
        Company company = companyRepository.findById(company_id).orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        return changeToDto(company);
    }

    @Override
    public Company getCompanyEntityById(Long company_id){
        return companyRepository.findById(company_id).orElseThrow(() -> new ResourceNotFoundException("Company not found"));
    }

    @Override
    public void updateCompany(Long company_id, UpdateCompanyRequest request) {
        Company company = companyRepository.findById(company_id).orElseThrow(() -> new ResourceNotFoundException("Not found"));
        company.setName(request.name());
        company.setDescription(request.description());
        companyRepository.save(company);
    }

    @Override
    public void deleteCompany(Long company_id) {
        try {

            if(getCompanyEntityById(company_id) != null){  // You can can use existById JPA method
                companyRepository.deleteById(company_id);
            }
        } catch (Exception e) {
            throw new ResourceNotFoundException("Company not found");
        }
    }
}
