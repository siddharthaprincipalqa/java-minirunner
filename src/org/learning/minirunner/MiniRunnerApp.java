package org.learning.minirunner;

import java.io.IOException;

public class MiniRunnerApp {
    public static void main(String[] args) throws IOException {
        TaskRunner runner = new TaskRunner();
        runner.register(new PrintMessageTask());
        runner.register(new PrintDateTask());
        runner.register(new FailingTask());
        runner.runAll();
        String report = runner.buildReport();
        ReportWriter reportWriter = new ReportWriter();
        reportWriter.writeReport(report, "task-report.txt");
    }
}
