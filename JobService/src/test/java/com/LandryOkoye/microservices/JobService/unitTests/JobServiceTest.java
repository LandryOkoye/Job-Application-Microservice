package com.LandryOkoye.microservices.JobService.unitTests;

import com.LandryOkoye.microservices.JobService.dto.CreateJobRequest;
import com.LandryOkoye.microservices.JobService.dto.JobDto;
import com.LandryOkoye.microservices.JobService.dto.UpdateJobRequest;
import com.LandryOkoye.microservices.JobService.model.Job;
import com.LandryOkoye.microservices.JobService.repository.JobRepository;
import com.LandryOkoye.microservices.JobService.service.JobService;
import org.apache.tomcat.util.buf.UDecoder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@WebMvcTest(JobServiceTest.class)
@AutoConfigureMockMvc
public class JobServiceTest {

    @MockitoBean
    private JobRepository jobRepository;

    @Autowired
    private JobService jobService;

    @Test
    void testCreateJob(){
        CreateJobRequest request = new CreateJobRequest(
                "Social Media Manager",
                "managing our social media accounts",
                "100k annual", "120k annual",
                "China");
        Job job = new Job();
        job.setId(1L);
        job.setTitle(request.title());
        job.setDescription(request.description());
        job.setMinSalary(request.minSalary());
        job.setMaxSalary(request.maxSalary());
        job.setLocation(request.location());
        /*
        * For example, if you are testing a JobService class that has a dependency on a JobRepository, you don't want your unit test to actually interact with
        *  a real database.
        * Instead, you use Mockito to create a "mock" jobRepository. This line of code then tells the mock to behave in a predictable way: any time the save method
        *  is called with any Job object, it should immediately return the specific job object you've provided. This allows you to verify that the JobService
        *  correctly calls the jobRepository.save method and receives the expected return value, all without touching a real database.
        * That's what the cod below does.
        * */
        when(jobRepository.save(any(Job.class))).thenReturn(job);

        JobDto result = jobService.createJob(request);

        assertThat(result.getId().equals(1L));

        verify(jobRepository, times(1)).save(any(Job.class)); // This snippet verifies that the jobRepository called the save method once
    }
    @Test
    void testUpdateJob(){
        // Given
        UpdateJobRequest request = new UpdateJobRequest("CEO", "Be the CEO and control stuffs");
        Job job = new Job(1L, "MD", "managing", "100k", "150k", "uk");

        // Mock the repository behaviour
        when(jobRepository.findById(job.getId())).thenReturn(Optional.of(job));
        when(jobRepository.save(any(Job.class))).thenReturn(job);

        // When
        jobService.updateJob(job.getId(), request);

        // Then
        // Verify that findById and save methods were called
        verify(jobRepository, times(1)).findById(job.getId());
        verify(jobRepository, times(1)).save(any(Job.class));

        // Assert that the job's fields were updated correctly
        assertEquals("CEO", job.getTitle());
    }
}
