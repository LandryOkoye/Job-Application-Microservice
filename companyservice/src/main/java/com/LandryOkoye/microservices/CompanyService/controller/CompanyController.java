package com.LandryOkoye.microservices.CompanyService.controller;

import com.LandryOkoye.microservices.CompanyService.dto.CompanyDto;
import com.LandryOkoye.microservices.CompanyService.dto.CreateCompanyRequest;
import com.LandryOkoye.microservices.CompanyService.dto.UpdateCompanyRequest;
import com.LandryOkoye.microservices.CompanyService.service.CompanyService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/company")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping("/create")
    public ResponseEntity<?> createCompany(@RequestBody CreateCompanyRequest request){
        try{
            CompanyDto company = companyService.createCompany(request);
            return ResponseEntity.status(CREATED).body(company);
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    };

    @GetMapping("/{company_id}")
    public ResponseEntity<?> getCompanyById(@PathVariable Long company_id){
        try {
            CompanyDto company = companyService.getCompanyById(company_id);
            return ResponseEntity.ok(company);
        } catch (Exception e) {
            return ResponseEntity.status(NOT_FOUND).body(NOT_FOUND);
        }
    }
    @GetMapping("/all")
    public ResponseEntity<?> getAllCompany(){
        try{
            return ResponseEntity.ok(companyService.getAllCompany());
        } catch (Exception e) {
            return ResponseEntity.status(NOT_FOUND).body(NOT_FOUND);
        }
    }

    @PutMapping("/update/{company_id}")
    public ResponseEntity<?> updateCompany(@PathVariable Long company_id, @RequestBody UpdateCompanyRequest request){
        try{
            companyService.updateCompany(company_id, request);
            return ResponseEntity.ok("Company details updated successfully");
        } catch (Exception e) {
            return ResponseEntity.status(NOT_FOUND).body(NOT_FOUND);
        }
    }

    @DeleteMapping("delete/{company_id}")
    public ResponseEntity<?> deleteCompany(@PathVariable Long company_id){
        try {
            companyService.deleteCompany(company_id);
            return ResponseEntity.ok("Company deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(NOT_FOUND).body(NOT_FOUND);
        }
    }
}
