package org.example.interviewPrep.comparator;

import java.util.Comparator;
import java.util.TreeSet;

public class Questions {
    public static void main(String[] args) {

        // Write a program to insert Integer objects into TreeSet where the default sorting order is descending.
        TreeSet<Nuts> treeSet = new TreeSet<Nuts>(new Comparator<Nuts>() {
            @Override
            public int compare(Nuts o1, Nuts o2) {
//                return o1.getName().compareTo(o2.getName());
//                return Integer.compare(o1.getPrice(), o2.getPrice());
                return o2.getName().compareTo(o1.getName());
            }
        });
        treeSet.add(new Nuts("Banana", 46));
        treeSet.add(new Nuts("Grapes", 109));
        treeSet.add(new Nuts("Papaya", 70));
        treeSet.add(new Nuts("Apple", 23));

        System.out.println("TreeSet without Sorting = \n" + treeSet);

    }
}
