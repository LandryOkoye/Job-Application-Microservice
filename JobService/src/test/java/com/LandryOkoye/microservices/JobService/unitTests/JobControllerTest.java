package com.LandryOkoye.microservices.JobService.unitTests;

import com.LandryOkoye.microservices.JobService.controller.JobController;
import com.LandryOkoye.microservices.JobService.service.JobService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(JobController.class)
@AutoConfigureMockMvc
public class JobControllerTest {

    private static String BASE_URL = "/jobs";
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JobService jobService;

    @Test
    void shouldCreateJob() throws Exception {
        String request = """
                "title": "Product Manager",
                "description": "product managing",
                "minSalary": "120k annually",
                "maxSalary": "170k annually",
                "location": "London"
                """;

        mockMvc.perform(MockMvcRequestBuilders
                .post(BASE_URL + "/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());

    }


}
