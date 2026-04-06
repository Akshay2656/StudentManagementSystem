package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CourseDao {

	public void addCourse() {
		try {
			Class.forName("org.postgresql.Driver");

			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");
			PreparedStatement pre = conn.prepareStatement("INSERT INTO courses VALUES(?,?,?)");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Your Course Id: ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter Your Course Name: ");
			String courseName = sc.nextLine();

			System.out.println("Enter Course Fees: ");
			double fees = sc.nextDouble();

			pre.setInt(1, id);
			pre.setString(2, courseName);
			pre.setDouble(3, fees);
			pre.execute();

			System.out.println("Course Added Successfully");
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void updateCourse() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("UPDATE courses SET courseName = ?, fees = ? WHERE id = ?");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Course Name To update: ");
			String courseName = sc.nextLine();

			System.out.println("Enter Course Fees: ");
			double fees = sc.nextDouble();

			System.out.println("Enter Your Course ID: ");
			int id = sc.nextInt();

			pre.setString(1, courseName);
			pre.setDouble(2, fees);
			pre.setInt(3, id);

			int rows = pre.executeUpdate();
			System.out.println(rows + " Record Updated.");

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void deleteCourse() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("DELETE FROM courses WHERE \"id \" = ?");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Course ID to Delete: ");
			int id = sc.nextInt();
			pre.setInt(1, id);

			int rows = pre.executeUpdate();

			if (rows > 0) {
				System.out.println(rows + " Record Deleted Successfully.");
			} else {
				System.err.println("Record Not Found.");
			}

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void viewCourseById() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("SELECT * FROM courses where \"id \" = ?");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your course Id: ");
			int id = sc.nextInt();

			pre.setInt(1, id);
			ResultSet result = pre.executeQuery();

			while (result.next()) {
				System.out.println(result.getInt(1) + " " + result.getString(2) + " " + result.getDouble(3));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void viewAllCourses() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("SELECT * FROM courses");

			ResultSet result = pre.executeQuery();

			while (result.next()) {
				System.out.println(result.getInt(1) + " " + result.getString(2) + " " + result.getDouble(3));
			}

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
