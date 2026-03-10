package com.chapter01.CreditCalculate;

public class ParallelExecutionDemo {

    public static void main(String[] args) throws Exception{
        CreditCalculatorService creditCalculatorService = new CreditCalculatorService();

        System.out.println("==== Sequential Execution ====");
        ExecutionTimer.measure(()-> creditCalculatorService.calculateCredit(1L));

        System.out.println("---- Parallel Execution ----");
        ExecutionTimer.measure(()-> {
            try{
                return creditCalculatorService.calculateCreditWithUnboundedThreads(1L);
            } catch(InterruptedException e){
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        });
    }
}
