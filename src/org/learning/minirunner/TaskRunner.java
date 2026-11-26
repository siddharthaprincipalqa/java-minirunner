package org.learning.minirunner;

import java.util.ArrayList;
import java.util.List;
public class TaskRunner {
    private final List<Task> tasks = new ArrayList<>();
    private final List<TaskResult> results = new ArrayList<>();

    public void register(Task task) {
        tasks.add(task);
    }
    public void runAll(){
        results.clear();
        for (Task task : tasks) {
            long startTime = System.nanoTime();
            try{
                task.execute();
                long durationMillis = (System.nanoTime() - startTime)/1_000_000;
                TaskResult taskResult = new TaskResult(task.getName(), TaskStatus.PASSED);
                taskResult.setDurationMillis(durationMillis);
                results.add(taskResult);
            }catch (RuntimeException e){
                long durationMillis = (System.nanoTime() - startTime)/1_000_000;
                TaskResult taskResult = new TaskResult(task.getName(), TaskStatus.FAILED);
                taskResult.setFailureMessage(e.getMessage());
                taskResult.setDurationMillis(durationMillis);
                results.add(taskResult);
            }
        }
    }
    public String buildReport(){
        StringBuilder report = new StringBuilder();
        int passedCount = 0;
        int failedCount = 0;
        for (TaskResult result : results){
            report.append(result.getTaskName())
                    .append(" : ")
                    .append(result.getStatus())
                    .append(" | Duration: ")
                    .append(result.getDurationMillis())
                    .append(" ms")
                    .append(System.lineSeparator());
            if(result.getFailureMessage() != null){
                report.append("Reason: ")
                        .append(result.getFailureMessage())
                        .append(System.lineSeparator());
            }
            if(result.getStatus() == (TaskStatus.PASSED)){
                passedCount++;
            }else if(result.getStatus() == (TaskStatus.FAILED)){
                failedCount++;
            }
        }
        report.append("Passed: ").append(passedCount).append(System.lineSeparator());
        report.append("Failed: ").append(failedCount).append(System.lineSeparator());
        report.append("Total: ").append(results.size()).append(System.lineSeparator());
        return report.toString();
    }
}
