package com.jobscheduler.entity.dto;

import java.time.LocalDateTime;

import com.jobscheduler.entity.enums.jobtype;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class CreateJobDto {
     private String name;
    
    private String description;
    
    @NotNull(message = "Job type is required")
    private jobtype jobType;
    
    @NotNull(message = "Next run time is required")
    private LocalDateTime nextRunTime;
    
    private String cronExpression; // Optional, for recurring jobs
    
    @NotNull(message = "isRecurring flag is required")
    private Boolean isRecurring;
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    private Integer maxRetries; // Optional, defaults to 3

}
