package org.example.interviewPrep.polymorphism;

public class Cricket {
    void overs(){
        System.out.println("Total Overs ");
    }

//    void overs(int overs) {
//        System.out.println("Total Overs : " + overs);
//    }

    void overs(double overs) {
        System.out.println("Double Overs : " + overs);
    }

    void overs(String format, int overs) {
        System.out.println("Total Overs of : " + format + " = " + overs);
    }
}
