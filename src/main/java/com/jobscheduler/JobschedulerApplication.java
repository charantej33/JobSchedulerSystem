package com.jobscheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.bind.annotation.RequestMapping;

@SpringBootApplication
@EnableScheduling
@RequestMapping("/api/jobschedulersystem")
public class JobschedulerApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobschedulerApplication.class, args);
		System.out.println("Job Scheduler Application Started Successfully. ready to perform");
	}

}
