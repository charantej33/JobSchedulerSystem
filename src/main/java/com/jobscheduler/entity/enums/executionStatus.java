package com.jobscheduler.entity.enums;

public enum executionStatus {
    PENDING,     // Waiting to execute
    RUNNING,     // Currently executing
    SUCCESS,     // Executed successfully
    FAILED,      // Execution failed
    RETRYING     // Retrying after failure

}
