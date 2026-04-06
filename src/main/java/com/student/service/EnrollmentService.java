package com.student.service;

import java.util.Scanner;

import com.student.dao.EnrollmentDao;

public class EnrollmentService {
	public void enrollmentMenu() {
		Scanner sc = new Scanner(System.in);
		
		EnrollmentDao edao = new EnrollmentDao();
		
		System.out.println("=====Enrollment Menu=====");
		System.out.println("1. Enrollment to the Course");
		System.out.println("2. View Enrollment");
		System.out.println("3. Delete Enrollment");
		System.out.println("4. Return to Enrollment Menu");
		
		System.out.println("Enter your choice");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1: 
			System.out.println("Enroll Student to Course: ");
			edao.enrollStudent();
			break;
			
		case 2:
			System.out.println("View Enrollment: ");
			edao.viewEnrollment();
			break;
		case 3:
			System.out.println("Delete Enrollment: ");
			edao.deleteEnrollment();
			break;
		
		case 4:
			System.out.println("Return to Enrollment Menu");
			break;
			
		default:
			System.err.println("Invalid Choice..");
		}
		
	}
}
