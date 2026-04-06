package com.student.main;

import java.util.Scanner;

import com.student.service.CourseService;
import com.student.service.EnrollmentService;
import com.student.service.StudentService;

public class StudentDriver {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		StudentService service1 = new StudentService();
		CourseService service2 = new CourseService();
		EnrollmentService service3 = new EnrollmentService();

		while (true) {
			System.out.println("\n======== Welcome to Student Management System ========");
			System.out.println("1. Student Menu");
			System.out.println("2. Course Menu");
			System.out.println("3. Enrollment Menu");
			System.out.println("4. Exit");

			System.out.println("Enter your choice..");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				service1.studentMenu();
				break;

			case 2:
				service2.courseMenu();
				break;

			case 3:
				service3.enrollmentMenu();;
				break;

			case 4:
				System.out.println("Exit");
				System.exit(0);
				break;

			default:
				System.err.println("Invalid Choice..");
				break;

			}

		}

	}
}
