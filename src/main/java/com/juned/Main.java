package com.juned;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Find Student by Roll No");
            System.out.println("4. Update Student Age");
            System.out.println("5. Delete Student");
            System.out.println("6. Delete ALL Students");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Student s = new Student();
                    System.out.print("Roll No: ");
                    s.setRollNo(sc.nextInt());
                    System.out.print("Name: ");
                    s.setsName(sc.next());
                    System.out.print("Age: ");
                    s.setsAge(sc.nextInt());
                    dao.addStudent(s);
                    System.out.println("✅ Student added");
                    break;

                case 2:
                    List<Student> list = dao.getAllStudents();
                    if (list.isEmpty()) {
                        System.out.println("No students found");
                    } else {
                        list.forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll No: ");
                    Student found = dao.getStudent(sc.nextInt());
                    System.out.println(found != null ? found : "Student not found");
                    break;

                case 4:
                    System.out.print("Roll No: ");
                    int r = sc.nextInt();
                    System.out.print("New Age: ");
                    int a = sc.nextInt();
                    dao.updateStudentAge(r, a);
                    System.out.println("✅ Updated");
                    break;

                case 5:
                    System.out.print("Roll No: ");
                    dao.deleteStudent(sc.nextInt());
                    System.out.println("✅ Deleted");
                    break;

                case 6:
                    int count = dao.deleteAllStudents();
                    System.out.println("✅ Deleted records: " + count);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}
