
import java.util.Scanner;

public class Day02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Variables and Data Types
        String name;
        int age;
        double cgpa;
        char grade;
        boolean isStudent;

        // 2. Taking User Input
        System.out.print("Kunal Datir ");
        name = sc.nextLine();

        System.out.print("20 ");
        age = sc.nextInt();

        System.out.print("9.27 ");
        cgpa = sc.nextDouble();

        System.out.print("O ");
        grade = sc.next().charAt(0);

        System.out.print("Are you a student? (true/false): ");
        isStudent = sc.nextBoolean();

        // 3. Displaying Information
        System.out.println("\n===== STUDENT PROFILE =====");

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Grade: " + grade);
        System.out.println("Student: " + isStudent);

        // 4. Type Casting
        int number = 100;
        double convertedNumber = number;

        System.out.println("\n===== TYPE CASTING =====");
        System.out.println("Integer: " + number);
        System.out.println("Converted to Double: " + convertedNumber);

        sc.close();
    }
}
