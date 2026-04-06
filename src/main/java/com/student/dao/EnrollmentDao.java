package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EnrollmentDao {
	public void enrollStudent() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");
			PreparedStatement pre = conn.prepareStatement("INSERT INTO enrollment VALUES(?,?,?)");

			Scanner sc = new Scanner(System.in);

			System.out.println("Enter Your Enrollment Id:");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter Your Grade: ");
			String grade = sc.nextLine();

			System.out.println("Enter Your Credits: ");
			int credits = sc.nextInt();

			pre.setInt(1, id);
			pre.setString(2, grade);
			pre.setInt(3, credits);

			pre.execute();
			System.out.println("Enrollment Added Successfully");

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void viewEnrollment() {
		try {
			Class.forName("org.postgresql.Driver");

			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("SELECT * FROM enrollment");
			ResultSet result = pre.executeQuery();

			while (result.next()) {
				System.out.println(result.getInt(1) + " " + result.getString(2) + " " + result.getInt(3));
			}

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void deleteEnrollment() {
		try {
			Class.forName("org.postgresql.Driver");

			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("DELETE FROM enrollment where id = ?");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter enrollment ID: ");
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
}
