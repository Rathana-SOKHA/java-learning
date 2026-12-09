package JavaCollection;

import java.util.LinkedList;
import java.util.Queue;

// A Queue is commonly used to process elements in order.

public class QueueExample {
    public static void main(String[] args) {
         Queue<String> jobs = new LinkedList<>();

        // Add jobs
        jobs.offer("Job A");
        jobs.offer("Job B");
        jobs.offer("Job C");

        System.out.println(jobs);

        // See next job
        System.out.println("Next: " + jobs.peek());

        // Process first job
        System.out.println("Processing: " + jobs.poll());

        System.out.println(jobs);
    }
}
