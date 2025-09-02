package com.LandryOkoye.microservices.CompanyService.UnitTests;

import com.LandryOkoye.microservices.CompanyService.repository.CompanyRepository;
import com.LandryOkoye.microservices.CompanyService.service.CompanyService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@WebMvcTest(CompanyService.class)
@AutoConfigureMockMvc
public class CompanyServiceTest {

    @Autowired
    private CompanyService companyService;

    @MockitoBean
    private CompanyRepository companyRepository;

    @Test
    void testCreateCompany(){

    }
}
