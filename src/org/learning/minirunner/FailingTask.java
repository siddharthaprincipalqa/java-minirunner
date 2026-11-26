package org.learning.minirunner;

public class FailingTask implements Task{

    @Override
    public String getName() {
        return "Failing Task";
    }

    @Override
    public void execute() {
        throw new RuntimeException("Intentional Failing Task");
    }
}
