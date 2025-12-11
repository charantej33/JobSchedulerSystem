package com.jobscheduler.entity.enums;

public enum jobStatus {
    ACTIVE,      // Job is scheduled and running
    PAUSED,      // Job is paused by user
    COMPLETED,   // One-time job finished successfully
    CANCELLED,   // Job was cancelled by user
    FAILED       // Job failed after max retries

}
