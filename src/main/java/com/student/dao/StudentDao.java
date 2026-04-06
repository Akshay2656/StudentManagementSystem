package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentDao {

	public void addStudent() {
		try {
			Class.forName("org.postgresql.Driver");

			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("INSERT INTO student VALUES(?,?,?,?)");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Id: ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter your Name: ");
			String name = sc.nextLine();

			System.out.println("Enter your Age: ");
			int age = sc.nextInt();

			System.out.println("Enter your Gender: ");
			String gender = sc.next();

			pre.setInt(1, id);
			pre.setString(2, name);
			pre.setInt(3, age);
			pre.setString(4, gender);

			pre.execute();

			System.out.println("Student Added Successfully..");

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateStudent() {
		Scanner sc = new Scanner(System.in);

		System.out.println("What do you want to update ?");
		System.out.println("1. Update Name");
		System.out.println("2. Update Age");
		System.out.println("3. Update Gender");
		System.out.println("4. Update All");

		System.out.println("Enter Your Choice: ");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			System.out.println("Update Name: ");
			updateName();
			break;
		case 2:
			System.out.println();
			updateAge();
			break;
		case 3:
			System.out.println();
			updateGender();
			break;
		case 4:
			System.out.println();
			updateAll();
			break;

		default:
			System.err.println("Invalid Choice");
		}

	}

	public void deleteStudent() {

		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			String sql = "DELETE FROM student where id = ?";
			PreparedStatement pre = conn.prepareStatement(sql);

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter id to Delete: ");
			int id = sc.nextInt();
			pre.setInt(1, id);
			int rows = pre.executeUpdate();

			if (rows > 0) {
				System.out.println("Record Deleted Successfully");
			} else {
				System.err.println("Record Not found.");
			}

			System.out.println(rows + " Record Deleted");

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void viewStudent() {
		try {
			Class.forName("org.postgresql.Driver");

			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			String sql = "SELECT * FROM student";
			PreparedStatement pre = conn.prepareStatement(sql);

			ResultSet result = pre.executeQuery();

			while (result.next()) {
				System.out.println(result.getInt("id") + " " + result.getString("name") + " " + result.getInt("age")
						+ " " + result.getString("gender"));
			}

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void updateName() {
		try {
			Class.forName("org.postgresql.Driver");

			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("UPDATE student Set name = ? WHERE id = ?");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your name: ");
			String name = sc.nextLine();

			System.out.println("Enter Your Id: ");
			int id = sc.nextInt();

			pre.setString(1, name);
			pre.setInt(2, id);

			int rows = pre.executeUpdate();
			System.out.println(rows + " Record Updated");

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateAge() {
		try {
			Class.forName("org.postgresql.Driver");

			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("UPDATE student Set age = ? WHERE id = ?");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Age: ");
			int age = sc.nextInt();

			System.out.println("Enter Your Id: ");
			int id = sc.nextInt();

			pre.setInt(1, age);
			pre.setInt(2, id);

			int rows = pre.executeUpdate();
			System.out.println(rows + " Record Updated");

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateGender() {
		try {
			Class.forName("org.postgresql.Driver");

			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			PreparedStatement pre = conn.prepareStatement("UPDATE student Set gender = ? WHERE id = ?");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Gender: ");
			String gender = sc.nextLine();

			System.out.println("Enter Your Id: ");
			int id = sc.nextInt();

			pre.setString(1, gender);
			pre.setInt(2, id);

			int rows = pre.executeUpdate();
			System.out.println(rows + " Record Updated");

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateAll() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/StudentManagementSystem",
					"postgres", "root");

			String sql = "UPDATE student Set name = ?, age = ?, gender = ? WHERE id = ?";
			PreparedStatement pre = conn.prepareStatement(sql);
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Name: ");
			String name = sc.next();

			System.out.println("Enter your Age: ");
			int age = sc.nextInt();

			System.out.println("Enter your Gender: ");
			String gender = sc.next();

			System.out.println("Enter your Id: ");
			int id = sc.nextInt();

			pre.setString(1, name);
			pre.setInt(2, age);
			pre.setString(3, gender);
			pre.setInt(4, id);

			int rows = pre.executeUpdate();

			System.out.println(rows + " Record updated");
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
