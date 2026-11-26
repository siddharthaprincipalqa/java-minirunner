package org.learning.minirunner;

public class PrintMessageTask implements Task {
    @Override
    public String getName() {
        return "PrintMessageTask";
    }

    @Override
    public void execute() {
        System.out.println("Hello from MiniRunner");
    }
}
