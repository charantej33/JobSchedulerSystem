package com.jobscheduler.entity.dto;

import java.time.LocalDateTime;

import com.jobscheduler.entity.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
     private Long id;
    private String username;
    private String email;
    private UserRole role;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
