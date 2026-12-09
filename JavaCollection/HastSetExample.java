package JavaCollection;

// HastSet stores unique elements

import java.util.HashSet;
import java.util.Set;

import java.util.HashMap;
import java.util.Map;

public class HastSetExample {
    public static void main(String[] args) {

        Set<String> skills = new HashSet<>();

        skills.add("Java");
        skills.add("JavaScript");
        skills.add("PHP");
        skills.add("Java");

        System.out.println(skills);
    }
}


// ========== HasMap ===========
// HashMap stores data as key-value pairs.


class HashMapExample {

    public static void main(String[] args) {

        Map<Integer, String> users = new HashMap<>();

        users.put(101, "Rathana");
        users.put(102, "Dara");
        users.put(103, "Sokha");

        System.out.println(users);
    }
}