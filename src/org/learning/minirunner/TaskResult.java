package org.learning.minirunner;

public class TaskResult {
    private final String taskName;
    private final TaskStatus status;
    private String failureMessage;
    private long durationMillis;
    public TaskResult(String taskName, TaskStatus status) {
        this.taskName = taskName;
        this.status = status;
    }
    public String getTaskName(){
        return taskName;
    }
    public TaskStatus getStatus(){
        return status;
    }
    public void setFailureMessage(String failureMessage){
        this.failureMessage = failureMessage;
    }
    public String getFailureMessage(){
        return failureMessage;
    }

    public void setDurationMillis(long durationMillis) {
        this.durationMillis = durationMillis;
    }

    public long getDurationMillis(){
        return durationMillis;
    }
}
