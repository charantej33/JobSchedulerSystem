package com.jobscheduler.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.jobscheduler.entity.Job;
import com.jobscheduler.entity.dto.CreateJobDto;
import com.jobscheduler.entity.dto.JobResponseDto;
import com.jobscheduler.entity.enums.jobStatus;
import com.jobscheduler.repositary.JobRepository;
import com.jobscheduler.repositary.UserRepositary;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;
    private final UserRepositary userRepository;
    @Transactional
    public JobResponseDto createJob(CreateJobDto request) {
        if (!userRepository.existsById(request.getUserId())) {
            throw new RuntimeException("User not found with id: " + request.getUserId());
        }
         if (request.getNextRunTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Next run time must be in the future");
        }
         if (request.getIsRecurring() && (request.getCronExpression() == null || request.getCronExpression().isBlank())) {
            throw new RuntimeException("Cron expression is required for recurring jobs");
        }
        if (request.getMaxRetries() == null) {
            request.setMaxRetries(3); // Default to 3 retries if not provided

    }
    Job job = Job.builder()
            .jobName(request.getName())
            .jobDescription(request.getDescription())
            .jobType(request.getJobType())
            .jobStatus(jobStatus.ACTIVE)
            .nextRunTime(request.getNextRunTime())  
            .cronExpression(request.getCronExpression())
            .isRecurring(request.getIsRecurring())
            .maxRetries(request.getMaxRetries()!= null ? request.getMaxRetries() : 3)
            .currentRetryCount(0)
            .userId(request.getUserId())
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();
             Job savedJob = jobRepository.save(job);
    return mapToResponse(savedJob);
    }
    private JobResponseDto mapToResponse(Job job) {
        return JobResponseDto.builder()
                .id(job.getJobId())
                .name(job.getJobName())
                .description(job.getJobDescription())
                .jobType(job.getJobType())
                .status(job.getJobStatus())
                .nextRunTime(job.getNextRunTime())
                .cronExpression(job.getCronExpression())
                .isRecurring(job.getIsRecurring())
                .userId(job.getUserId())
                .createdAt(job.getCreatedAt())
                .build();
    }
    public JobResponseDto getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));
        return mapToResponse(job);
    }
    public List<JobResponseDto> getJobsByUserId(Long userId) {
        List<Job> jobs = jobRepository.findByUserId(userId);
        return jobs.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}
