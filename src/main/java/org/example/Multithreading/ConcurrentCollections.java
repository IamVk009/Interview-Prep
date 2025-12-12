package org.example.Multithreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentCollections {
    public static void main(String[] args) {

        // Understanding the cause of ConcurrentModificationException by using Traditional Collection i.e. ArrayList in this case.

        // Create a modifiable list
        List<String> fruits = new ArrayList<>();

        // Add elements to the list
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");

        // Let's try to perform some operations on this list concurrently using multiple threads.

        // Thread 1 Will Print the list.
        Runnable t1 = () -> {
            try {
                for (String fruit : fruits) {
                    System.out.println(fruit);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        // Thread 2 Will Add Elements to the list.
        Runnable t2 = () -> {
            fruits.add("Watermelon");
            fruits.add("Papaya");
            fruits.add("Guava");
        };

        // Let's start both the threads one by one.
//        new Thread(t1).start();
//        new Thread(t2).start();

        // Here, once we ran both the thread, while thread 1 is trying to print the already existing elements in the list, at the same time
        // thread2 is trying to modify that same list by adding new elements. Which caused ConcurrentModificationException.

        // Overcome this Issue by using Concurrent Collection instead of Traditional Collections.
        // In this case we are going to use CopyOnWriteArrayList concurrent collection.

        // Create a modifiable list
        List<String> fruitsList = new CopyOnWriteArrayList<>();

        // Add elements to the list
        fruitsList.add("Apple");
        fruitsList.add("Banana");
        fruitsList.add("Cherry");
        fruitsList.add("Date");

        // Thread 1 will print the existing elements in the array.
        Runnable thread1 = () -> {
          for (String fruit : fruitsList) {
              System.out.println(fruit);
              try {
                  Thread.sleep(1000);
              } catch (InterruptedException e) {
                  throw new RuntimeException(e);
              }
          }
        };

        // At the same time Thread 2 will try to modify the list by adding new elements to it.
        Runnable thread2 = () -> {
          fruitsList.add("Pinapple");
          fruitsList.add("Mango");
          fruitsList.add("Grapes");
        };

        // Starting both the threads one by one
//        new Thread(thread1).start();
//        new Thread(thread2).start();

        // Since we are using Concurrent collections this time, what will happen is - first thread1 will complete its operation
        // of printing all the elements and then only thread2 will get the access of the list to modify it by adding new elements.
        // If we start thread2 first and then thread1, we will be able to see newly added elements also getting printed in this case.

        new Thread(thread2).start();
        new Thread(thread1).start();
    }
}
