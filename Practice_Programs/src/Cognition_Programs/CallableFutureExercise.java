package Cognition_Programs;
/* Use callable and future for async execution
Write a java program to demonstrate the usage of the callable and future 
interfaces for executing tasks asynchronously and obtaining their results */
import java.util.concurrent.*;
public class CallableFutureExercise {
    public static void main(String[] args){// Create a thread pool with a single worker thread
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future <String> future = executor.submit(new Task());// Submit a Callable task to the executor
        //Perform other operations while the task is executing
        try {// wait for the task to complete and get the result
            String result = future.get();
            System.out.println("Task result :"+result);
        }catch(InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        executor.shutdown();
    }
    static class Task implements Callable<String> {
        @Override
        public String call() throws Exception {// perform the task and return the results
            Thread.sleep(2000);
            return "Task completed!";
        }
    }
}