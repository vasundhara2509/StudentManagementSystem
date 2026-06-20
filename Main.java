import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Sort Students by Marks");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                students.add(new Student(id, name, marks));

                System.out.println("Student Added Successfully!");

            } else if (choice == 2) {

                if (students.isEmpty()) {

                    System.out.println("No Students Found");

                } else {

                    System.out.println("\nStudent Records:");

                    for (Student s : students) {

                        System.out.println(
                                "ID: " + s.id +
                                ", Name: " + s.name +
                                ", Marks: " + s.marks);
                    }
                }

            } else if (choice == 3) {

                System.out.print("Enter Student ID to Search: ");
                int searchId = sc.nextInt();

                boolean found = false;

                for (Student s : students) {

                    if (s.id == searchId) {

                        System.out.println("Student Found!");
                        System.out.println(
                                "ID: " + s.id +
                                ", Name: " + s.name +
                                ", Marks: " + s.marks);

                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student Not Found!");
                }

            } else if (choice == 4) {

                System.out.print("Enter Student ID to Delete: ");
                int deleteId = sc.nextInt();

                boolean deleted = false;

                for (int i = 0; i < students.size(); i++) {

                    if (students.get(i).id == deleteId) {

                        students.remove(i);

                        System.out.println("Student Deleted Successfully!");

                        deleted = true;
                        break;
                    }
                }

                if (!deleted) {
                    System.out.println("Student Not Found!");
                }

            } else if (choice == 5) {

                Collections.sort(students, new Comparator<Student>() {

                    public int compare(Student s1, Student s2) {
                        return Double.compare(s2.marks, s1.marks);
                    }
                });

                System.out.println("Students Sorted By Marks!");

            } else if (choice == 6) {

                System.out.println("Thank You!");
                break;

            } else {

                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}