package com.jobscheduler.repositary;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobscheduler.entity.Job;
import com.jobscheduler.entity.enums.jobStatus;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    
    List<Job> findByUserId(Long userId);

     List<Job> findByNextRunTimeBeforeAndJobStatus(LocalDateTime now, jobStatus active);



}
