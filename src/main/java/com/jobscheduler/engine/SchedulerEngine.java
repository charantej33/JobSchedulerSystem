package com.jobscheduler.engine;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.support.CronExpression;
import org.springframework.stereotype.Component;

import com.jobscheduler.entity.Job;
import com.jobscheduler.entity.enums.jobStatus;
import com.jobscheduler.repositary.JobExecutionRepository;
import com.jobscheduler.repositary.JobRepository;
import com.jobscheduler.service.ExecutionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class SchedulerEngine {
    private final JobExecutor jobExecutor;
    private final JobExecutionRepository jobExecutionRepository;
    private final ExecutionService executionService;
    private final JobRepository jobRepository;

        @Scheduled(fixedRate=6000)
    public void pollAndExecuteJobs() {
       log.info("Scheduler running at: {}", LocalDateTime.now());
        List<Job> dueJobs = jobRepository.findByNextRunTimeBeforeAndJobStatus(
                LocalDateTime.now(), 
                jobStatus.ACTIVE
        );
        log.info("Found {} due jobs", dueJobs.size());

        // Execute each due job
        for (Job job : dueJobs) {
            try {
                executeAndUpdateJob(job);
            } catch (Exception e) {
                log.error("Error executing job with ID {}: {}", job.getJobId(), e.getMessage());
                 handleJobFailure(job, e);
            }
        }
    }

        private void executeAndUpdateJob(Job job) {
            log.info("Executing job: {} (Type: {})", job.getJobName(), job.getJobType());
        
        // Execute the job
        boolean success = jobExecutor.execute(job);
        
        if (success) {
            // Update last executed time
            job.setLastExecutedAt(LocalDateTime.now());
            
            // If recurring, calculate next run time
            if (job.getIsRecurring()) {
                LocalDateTime nextRun = calculateNextRunTime(job.getCronExpression());
                job.setNextRunTime(nextRun);
                log.info("Next run scheduled for: {}", nextRun);
            } else {
                // One-time job, mark as completed
                job.setJobStatus(jobStatus.COMPLETED);
                log.info("One-time job completed: {}", job.getJobName());
            }
            
            // Reset retry count on success
            job.setCurrentRetryCount(0);
        }
        
        // Save updated job
        jobRepository.save(job);
        }

        private LocalDateTime calculateNextRunTime(String cronExpression) {
                 try {
            CronExpression cron = CronExpression.parse(cronExpression);
            return cron.next(LocalDateTime.now());
        } catch (Exception e) {
            log.error("Invalid cron expression: {}", cronExpression);
            // Fallback: run again after 1 day
            return LocalDateTime.now().plusDays(1);
        }

        }

        private void handleJobFailure(Job job, Exception e) {
            job.setCurrentRetryCount(job.getCurrentRetryCount() + 1);
        
        // Check if max retries reached
        if (job.getCurrentRetryCount() >= job.getMaxRetries()) {
            job.setJobStatus(jobStatus.FAILED);
            log.error("Job {} failed after {} retries", job.getJobId(), job.getMaxRetries());
        } else {
            // Schedule retry after 5 minutes
            job.setNextRunTime(LocalDateTime.now().plusMinutes(5));
            log.info("Job {} will retry in 5 minutes (Attempt {}/{})", 
                    job.getJobId(), job.getCurrentRetryCount(), job.getMaxRetries());
        }
        
        jobRepository.save(job);
        }


}
