import java.util.Scanner;

public class StudentRecord {

    public static void main(String[] args) {
System.out.println("Student Record Application Started");

        System.out.println("Welcome to Student Management System");


        int[] ids = {101, 102, 103};
        String[] names = {"Baavana", "Priya", "Arun"};

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        int searchId = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < ids.length; i++) {

            if (ids[i] == searchId) {
                System.out.println("Student Found!");
                System.out.println("ID: " + ids[i]);
                System.out.println("Name: " + names[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }

        sc.close();
    }
}