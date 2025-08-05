package com.example.studentrecordmanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementRecordSystem {
	private static ArrayList<Student> students = new ArrayList<>();
	private static Scanner sc  = new Scanner(System.in);
	
	public static void main(String[] args) {
        while (true) {
            displayMenu();
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                	singleStudent();
                	break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting the Student Management System");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice entered! Please try again.");
            }
        }
	}
	
	private static void displayMenu() {
        System.out.println("\n=== Student Record Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. View Single Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }
	
		
	private static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Student student : students) {
        	if (student.getId() == id ) {
        		System.out.println("Student with ID " + id + " already exists!");
                return;
        	}
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter Student Marks: ");
        double marks = sc.nextDouble();
        
        students.add(new Student(id, name, marks));
        System.out.println("New student added successfully!");
        
        }
	private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
        } else {
            System.out.println("=== Student List ===");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
	
	private static void singleStudent() {
		System.out.println("Enter student ID to view : "  );
		int id =sc.nextInt();
		Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }
        System.out.println(student);
        
	}
	
	private static Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
	
	private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = Integer.parseInt(sc.next());
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }
        sc.nextLine();
        System.out.print("Enter new Name (or enter 'no' to keep '" + student.getName() + "'): ");
        String name = sc.nextLine().trim();
        if (!name.equals("no")) {
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty! Keeping previous value.");
            } else {
                student.setName(name);
            }
        }

        System.out.print("Enter new Marks (enter -1 to keep " + student.getMarks() + "): ");
        try {
            double marks = Double.parseDouble(sc.next());
            if (marks != -1) {
                student.setMarks(marks);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid marks! Keeping previous value.");
        }

        System.out.println("Student updated successfully!");
    }
	
	private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted successfully!");
    }
}
