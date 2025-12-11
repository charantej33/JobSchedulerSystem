package com.jobscheduler.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.jobscheduler.entity.JobExecution;
import com.jobscheduler.repositary.JobExecutionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExecutionService {
    private final JobExecutionRepository jobExecutionRepository;

    public List<JobExecution> getExecutionsByJobId(Long jobId) {
        return jobExecutionRepository.findByJobIdOrderByExecutionTimeDesc(jobId);
    }
     public JobExecution getExecutionById(Long id) {
        return jobExecutionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Execution not found with id: " + id));
    }

}
