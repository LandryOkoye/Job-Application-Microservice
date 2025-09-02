package com.LandryOkoye.microservices.CompanyService.UnitTests;

import com.LandryOkoye.microservices.CompanyService.controller.CompanyController;
import com.LandryOkoye.microservices.CompanyService.service.CompanyService;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@WebMvcTest(CompanyController.class)
@AutoConfigureMockMvc
public class CompanyControllerTest {

    @MockitoBean
    private CompanyService companyService;

}
