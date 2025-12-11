package com.jobscheduler.repositary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobscheduler.entity.JobExecution;

import ch.qos.logback.classic.spi.Configurator.ExecutionStatus;

@Repository
public interface JobExecutionRepository extends JpaRepository<JobExecution, Long> {

    List<JobExecution> findByJobId(Long jobId);
    
    List<JobExecution> findByStatus(ExecutionStatus status);
    
    List<JobExecution> findByJobIdOrderByExecutionTimeDesc(Long jobId);

}
