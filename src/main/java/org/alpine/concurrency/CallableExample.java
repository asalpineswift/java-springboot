package org.alpine.concurrency;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;

public class CallableExample {
    // Callable interface used by executor service only.



    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Callable<Integer> tasks = () -> {
            System.out.println("["+ Thread.currentThread().getName()+ "]: started"  );
            Thread.sleep(2000);
            System.out.println("["+ Thread.currentThread().getName()+ "]: processed this tasks returning 10"  );
            return 10;
        };
        System.out.println("[" + Thread.currentThread().getName()+ "]: This is psvm thread " );

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<Integer> tk = executorService.submit(tasks);
        for (int i =0; i < 5; i++){
            Thread.sleep(1200);
            System.out.println("[" + Thread.currentThread().getName()+ "]: print it: " + i );
        }
        System.out.println("[" + Thread.currentThread().getName()+ "]: print returned value: " + tk.get());

        return;
        //Output

    }

    public static void differentTypesOfExecutors(){
        try{
            Executors.newSingleThreadExecutor(new ThreadFactory() {
                // custom thread factory
                //  with prefix
                @Override
                public Thread newThread(Runnable r) {
                    Thread thread = new Thread(r);
                    thread.setName("new thread");
                    return null;
                }
            });
            Executors.newSingleThreadExecutor();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
