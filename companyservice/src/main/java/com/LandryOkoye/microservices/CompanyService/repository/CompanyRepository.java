package com.LandryOkoye.microservices.CompanyService.repository;

import com.LandryOkoye.microservices.CompanyService.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
