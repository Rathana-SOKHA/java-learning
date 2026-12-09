package JavaCollection;

import java.util.LinkedList;
import java.util.List;

public class LinkExample {

    public static void main(String[] args) {
        System.out.println("hello");

        List<String> jobs = new LinkedList<>();

        jobs.add("Frontend Developer");
        jobs.add("Backend Developer");
        jobs.add("Software Developer");

        System.out.println(jobs);
    }
}