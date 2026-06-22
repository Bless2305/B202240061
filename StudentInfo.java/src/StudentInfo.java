import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter full name: ");
        String name = input.nextLine();

        System.out.print("Enter Index Number: ");
        String indexNumber = input.nextLine();

        System.out.print("Enter age: ");
        int age = input.nextInt();

        System.out.print("Gender (M/F): ");
        char gender = input.next().charAt(0);
        input.nextLine();

        System.out.print("Enter Department: ");
        String department = input.nextLine();

        System.out.print("Enter Current Level: ");
        int level = input.nextInt();

        System.out.print("Enter GPA: ");
        double gpa = input.nextDouble();

        //  Adult Status
        String adultStatus;
        if (age >= 18) {
            adultStatus = "YES";
        } else {
            adultStatus = "NO";
        }

        // GPA determination
        String academicClass;
        if (gpa >= 3.5 && gpa <= 4.0) {
            academicClass = "First Class";
        } else if (gpa >= 3.0 && gpa <= 3.49) {
            academicClass = "Second Class Upper";
        } else if (gpa >= 2.5 && gpa <= 2.99) {
            academicClass = "Second Class Lower";
        } else {
            academicClass = "Pass";
        }

        //output
        System.out.println("\n===== STUDENT PROFILE =====");
        System.out.println("Name: " + name);
        System.out.println("Index: " + indexNumber);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("GPA: " + gpa);
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);
    }
}