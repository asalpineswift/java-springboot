package org.alpine.concurrency;

public class RunnableExample {
    // Implementing no return type concurrency

    public static void main(String[] args) {

        System.out.println("[" + Thread.currentThread().getName()+ "]: This is psvm thread " );
        // Runnable is a functional interface with no return type.
        Runnable task = () -> System.out.println("["+ Thread.currentThread().getName()+ "]: Running separately on this thread"  );

        Thread thread = new Thread(task); // New thread created with the void tasks -> that's a runnable

        thread.start(); // spawns new thread and dont call run method directly.
        // basically new thread started with that tasks - and executes the run method to implement the configured task.

        //OP:
        // [main]: This is psvm thread
        // [Thread-0]: Running separately on this thread
    }


}
