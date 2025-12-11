package com.jobscheduler.entity.dto;

import java.time.LocalDateTime;

import com.jobscheduler.entity.enums.jobStatus;
import com.jobscheduler.entity.enums.jobtype;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobResponseDto {
private Long id;
    private String name;
    private String description;
    private jobtype jobType;
    private jobStatus status;
    private LocalDateTime nextRunTime;
    private String cronExpression;
    private Boolean isRecurring;
    private Long userId;
    private LocalDateTime createdAt;
  

}
