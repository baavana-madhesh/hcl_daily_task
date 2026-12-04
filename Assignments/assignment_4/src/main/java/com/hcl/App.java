
package com.hcl;

public class App {

    public static double calculateAverage(int[] marks) {

        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return (double) total / marks.length;
    }

    public static void main(String[] args) {

        int[] marks = {80, 90, 70};

        double average = calculateAverage(marks);

        System.out.println("Average: " + average);
    }
}
