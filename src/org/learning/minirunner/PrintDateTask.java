package org.learning.minirunner;

public class PrintDateTask implements Task{

    @Override
    public String getName(){
        return "Print DateTask";
    }

    @Override
    public void execute(){
        System.out.println(java.time.LocalDate.now());
    }

}
