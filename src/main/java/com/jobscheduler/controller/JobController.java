package com.jobscheduler.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobscheduler.entity.Job;
import com.jobscheduler.entity.dto.CreateJobDto;
import com.jobscheduler.entity.dto.JobResponseDto;
import com.jobscheduler.service.JobService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService jobService;

 @PostMapping
    public ResponseEntity<JobResponseDto> createJob(@Valid @RequestBody CreateJobDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobService.createJob(request));
    }

     @GetMapping("/jobs/{id}")
    public ResponseEntity<JobResponseDto> getJobById(@PathVariable Long jobId) {
        return ResponseEntity.ok(jobService.getJobById(jobId));
    }
    
    @GetMapping("/users/{userId}")
    public ResponseEntity<List<JobResponseDto>> getJobsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(jobService.getJobsByUserId(userId));
    }

}
