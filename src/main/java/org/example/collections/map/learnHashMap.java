package org.example.collections.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class learnHashMap {
    public static void main(String[] args) {
       /*
            Create a Map<Integer, String> to store student IDs and names.
            Add 5 students.
            Print all student entries.
            Retrieve a name by student ID.
            Remove a student by ID.
        */

        Map<Integer, String> studentDetails = new HashMap<>();
        studentDetails.put(1, "Sachin");
        studentDetails.put(2, "Sehwag");
        studentDetails.put(3, "Rohit");
        studentDetails.put(4, "Manoj");
        studentDetails.put(5, "Suresh");

        System.out.println(studentDetails);
        String s = studentDetails.get(4);
        System.out.println(s);
        studentDetails.remove(4);
        System.out.println(studentDetails);
        String s1 = studentDetails.get(4);
        // learn entryset and other set operations
        System.out.println("Entryset : " + studentDetails.entrySet());
        Set<Map.Entry<Integer, String>> entries = studentDetails.entrySet();
        for (Map.Entry<Integer, String> entry: entries) {
            entry.getKey();
            entry.getValue();
        }

        System.out.println("Keyset : " + studentDetails.keySet());
        Set<Integer> integers = studentDetails.keySet();
        System.out.println("Values : " + studentDetails.values());
        Collection<String> values = studentDetails.values();
    }
}
