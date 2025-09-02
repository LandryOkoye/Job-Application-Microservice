package com.LandryOkoye.microservices.JobService.integrationTest;

import com.LandryOkoye.microservices.JobService.dto.CreateJobRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class JobServiceIntegrationTests {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @LocalServerPort
    private int port;

    private static String baseUrl = "http://localhost";

    @BeforeEach
    void setUp(){
        baseUrl = baseUrl + ":" + port;
    }

    @Test
    public void createJob(){

    }
}
