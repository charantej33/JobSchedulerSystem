package com.jobscheduler.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.jobscheduler.entity.enums.jobStatus;
import com.jobscheduler.entity.enums.jobtype;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jobs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;

    @Column(nullable = false)
    private String jobName;

    @Column(length=500)
    private String jobDescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private jobtype jobType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private jobStatus jobStatus;

     @Column(nullable = false)
    private LocalDateTime nextRunTime;
    
    private String cronExpression;

     @Column(nullable = false)
    private Boolean isRecurring;
    
    // Retry configuration
    @Column(nullable = false)
    private Integer maxRetries;
    
    @Column(nullable = false)
    private Integer currentRetryCount;
    
    // User association
    @Column(nullable = false)
    private Long userId;
    
    // Audit fields
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    private LocalDateTime lastExecutedAt;

}
