Job Scheduler System - Spring Boot

This project is a backend service built using Java Spring Boot. It allows users to create, schedule, execute, and manage jobs. Jobs can run once or repeat at defined intervals. The system is designed with clean architecture and includes scheduling, retry handling, and logging capabilities.

Features
--------
1. Job Submission
   - Submit jobs to run immediately or at a specific future time.
   - Jobs may contain metadata and job type information.

2. Recurring Jobs
   - Supports hourly, daily, weekly, monthly, or cron-based recurring schedules.

3. Job Management
   - View job status (scheduled, running, completed, failed).
   - Cancel jobs.
   - Reschedule jobs.
   - Trigger jobs manually.

4. Failure Handling
   - Jobs are automatically retried based on retry policies.
   - Supports exponential backoff.
   - Logs reasons for failure.

5. Logging and Monitoring
   - Each job execution is logged.
   - Execution history can be used for debugging.
   - System monitoring is available through Spring Boot Actuator.

Project Structure
-----------------
api/                -> REST controllers and DTOs
application/        -> Business logic (use cases)
domain/             -> Core domain models (Job, Schedule, Execution)
infra/              -> Database entities, JPA repositories, scheduler engine, worker service
config/             -> Application configuration classes
common/             -> Shared utilities and exception handling

Technologies Used
-----------------
Java 21
Spring Boot 3.x
Spring Data JPA
Quartz Scheduler / Spring Scheduler
MySQL
JUnit 5
Testcontainers (optional)

API Overview
------------
POST /api/v1/jobs            -> Submit a new job
GET  /api/v1/jobs/{id}       -> Get job details
POST /api/v1/jobs/{id}/run-now   -> Run job immediately
PUT  /api/v1/jobs/{id}/reschedule -> Update schedule
POST /api/v1/jobs/{id}/cancel     -> Cancel job

Database Overview
-----------------
users              -> User details
jobs               -> Job metadata
schedules          -> Schedule definitions
executions         -> Execution history
retry_policies     -> Retry configurations
