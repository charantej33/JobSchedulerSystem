package com.jobscheduler.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.jobscheduler.entity.enums.executionStatus;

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
@Table(name = "job_executions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobExecution {
    
 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Long jobId;
    
    @Column(nullable = false)
    private LocalDateTime executionTime;
    
    private LocalDateTime completionTime;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private executionStatus status;
    
    @Column(nullable = false)
    private Integer retryCount;
    
    @Column(length = 1000)
    private String errorMessage;
    
    private Long duration; // in milliseconds
    
    @Column(columnDefinition = "TEXT")
    private String logs;
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
