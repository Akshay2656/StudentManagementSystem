package com.student.service;

import java.util.Scanner;

import com.student.dao.CourseDao;

public class CourseService {
	public void courseMenu() {
		Scanner sc = new Scanner(System.in);
		
		CourseDao cdao = new CourseDao();
		
		System.out.println("\n=====Course Service=====");
		System.out.println("1. Add Course");
		System.out.println("2. Update Course");
		System.out.println("3. Delete Course");
		System.out.println("4. View Course By Id");
		System.out.println("5. View All Course");
		System.out.println("6. Return to Course Menu");
		
		System.out.println("Enter Your Choice..");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("Add Course");
			cdao.addCourse();
			break;
		case 2:
			System.out.println("Update Course");
			cdao.updateCourse();
			break;
		case 3:
			System.out.println("Delete Course");
			cdao.deleteCourse();
			break;
		case 4:
			System.out.println("View Course");
			cdao.viewCourseById();
			break;
		case 5:
			System.out.println("View All Course");
			cdao.viewAllCourses();
			break;
		case 6:
			System.out.println("Return to Course Menu");
			break;
		default:
			System.err.println("Invalid Choice");
		}
	}
}
