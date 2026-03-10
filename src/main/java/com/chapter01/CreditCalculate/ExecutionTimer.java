package com.chapter01.CreditCalculate;

import java.util.concurrent.Callable;

public class ExecutionTimer {

    public static <T> T measure(Callable<T> task) throws Exception{
        long startTime = System.nanoTime();
        try{
            return task.call();
        }finally{
            long endTime = System.nanoTime();
            long duration = (endTime - startTime)/1000000;
            System.out.println("Execution time: "+duration+" ms");
        }

    }
}
