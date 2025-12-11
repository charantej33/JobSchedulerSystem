package com.jobscheduler.engine;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.jobscheduler.entity.Job;
import com.jobscheduler.entity.JobExecution;
import com.jobscheduler.entity.enums.executionStatus;
import com.jobscheduler.entity.enums.jobtype;
import com.jobscheduler.repositary.JobExecutionRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class JobExecutor {
    private  final JobExecutionRepository jobExecutionRepository;

    public boolean execute(Job job){
          LocalDateTime startTime = LocalDateTime.now();
        JobExecution execution = createExecutionRecord(job, startTime);
          try {
            // Execute based on job type
            String logMessage = executeJobByType(job);
            
            // Mark as success
            LocalDateTime endTime = LocalDateTime.now();
            execution.setStatus(executionStatus.SUCCESS);
            execution.setCompletionTime(endTime);
            execution.setDuration(calculateDuration(startTime, endTime));
            execution.setLogs(logMessage);
            
            jobExecutionRepository.save(execution);
            return true;
            
        } catch(Exception  e){
            // Mark as failure
            LocalDateTime endTime = LocalDateTime.now();
            execution.setStatus(executionStatus.FAILED);
            execution.setCompletionTime(endTime);
            execution.setDuration(calculateDuration(startTime, endTime));
            execution.setLogs(e.getMessage());
            
            jobExecutionRepository.save(execution);
            log.error("Job execution failed: {}", e.getMessage());
        }
        return false;
        
    }

    private Long calculateDuration(LocalDateTime startTime, LocalDateTime endTime) {
      return java.time.Duration.between(startTime, endTime).toMillis();
    }

    private String executeJobByType(Job job) {
     String message;
        
        if (job.getJobType() == jobtype.MEETING) {
            message = String.format("✅ MEETING STARTED: %s at %s", 
                    job.getJobName(), LocalDateTime.now());
            System.out.println(message);
            log.info(message);
            
        } else if (job.getJobType() == jobtype.EMAIL) {
            message = String.format("📧 EMAIL SENT: %s at %s", 
                    job.getJobName(), LocalDateTime.now());
            System.out.println(message);
            log.info(message);
            
        } else {
            throw new IllegalArgumentException("Unknown job type: " + job.getJobType());
        }
        
        return message;
    }

    private JobExecution createExecutionRecord(Job job, LocalDateTime startTime) {
      return JobExecution.builder()
                .jobId(job.getJobId())
                .executionTime(startTime)
                .status(executionStatus.RUNNING)
                .retryCount(job.getCurrentRetryCount())
                .build();
    }


}
