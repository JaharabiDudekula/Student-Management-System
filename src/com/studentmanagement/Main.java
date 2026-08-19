package com.studentmanagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                Student student = new Student();

                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();

                System.out.print("Enter Student Name: ");
                String name = sc.next();

                System.out.print("Enter Student Age: ");
                int age = sc.nextInt();

                System.out.print("Enter Student Branch: ");
                String branch = sc.next();

                student.setId(id);
                student.setName(name);
                student.setAge(age);
                student.setBranch(branch);

                studentDAO.addStudent(student);

            } else if (choice == 2) {

                studentDAO.viewStudents();

            } 
           else if (choice == 3) {

            System.out.print("Enter Student ID to search: ");
            int id = sc.nextInt();

            studentDAO.searchStudent(id);
           }
           else if (choice == 4) {

        	    System.out.print("Enter Student ID to update: ");
        	    int id = sc.nextInt();

        	    System.out.print("Enter new Student Name: ");
        	    String name = sc.next();

        	    System.out.print("Enter new Student Age: ");
        	    int age = sc.nextInt();

        	    System.out.print("Enter new Student Branch: ");
        	    String branch = sc.next();

        	    studentDAO.updateStudent(id, name, age, branch);

        	} 
           else if (choice == 5) {

        	    System.out.print("Enter Student ID to delete: ");
        	    int id = sc.nextInt();

        	    studentDAO.deleteStudent(id);

        	} 
            else if (choice == 6) {

                System.out.println("Thank you for using Student Management System!");
                break;

            } else {

                System.out.println("Invalid choice. Please try again.");

            }
        }

        sc.close();
    }
}