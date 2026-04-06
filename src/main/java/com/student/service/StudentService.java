package com.student.service;

import java.util.Scanner;

import com.student.dao.StudentDao;

public class StudentService {
	public void studentMenu() {
		Scanner sc = new Scanner(System.in);
		StudentDao sdao = new StudentDao();

		System.out.println("====Student Service====");
		System.out.println("1. Add Student");
		System.out.println("2. Update Student");
		System.out.println("3. Delete Student");
		System.out.println("4. View Student");
		System.out.println("5. Return Student Menu");
  
		System.out.println("Enter your choice");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			System.out.println("Add Student");
			sdao.addStudent();
			break;

		case 2:
			System.out.println("Update Student.");
			sdao.updateStudent();
			break;

		case 3:
			System.out.println("Delete Student.");
			sdao.deleteStudent();
			break;
			
		case 4:
			System.out.println("View Student.");
			sdao.viewStudent();
			break;
			
		case 5:
			System.err.println("Return to Student Menu");
			
			break;
			
		default:
			System.err.println("Invalid Choice..");
			
		}

	}

}
