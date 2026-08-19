package com.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {
	public void viewStudents() {

	    String sql = "SELECT * FROM students";

	    try {
	        Connection connection = DBConnection.getConnection();

	        PreparedStatement statement = connection.prepareStatement(sql);

	        java.sql.ResultSet resultSet = statement.executeQuery();

	        System.out.println("\n===== Student Details =====");

	        while (resultSet.next()) {

	            System.out.println("ID: " + resultSet.getInt("id"));
	            System.out.println("Name: " + resultSet.getString("name"));
	            System.out.println("Age: " + resultSet.getInt("age"));
	            System.out.println("Branch: " + resultSet.getString("branch"));

	            System.out.println("----------------------");
	        }

	    } catch (Exception e) {
	        System.out.println("Failed to retrieve students.");
	        e.printStackTrace();
	    }
	}
	public void deleteStudent(int id) {

	    String sql = "DELETE FROM students WHERE id = ?";

	    try {
	        Connection connection = DBConnection.getConnection();

	        PreparedStatement statement = connection.prepareStatement(sql);

	        statement.setInt(1, id);

	        int rows = statement.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Student deleted successfully!");
	        } else {
	            System.out.println("Student with ID " + id + " not found.");
	        }

	    } catch (Exception e) {
	        System.out.println("Failed to delete student.");
	        e.printStackTrace();
	    }
	}
	public void searchStudent(int id) {

	    String sql = "SELECT * FROM students WHERE id = ?";

	    try {
	        Connection connection = DBConnection.getConnection();

	        PreparedStatement statement = connection.prepareStatement(sql);

	        statement.setInt(1, id);

	        java.sql.ResultSet resultSet = statement.executeQuery();

	        if (resultSet.next()) {

	            System.out.println("\n===== Student Found =====");
	            System.out.println("ID: " + resultSet.getInt("id"));
	            System.out.println("Name: " + resultSet.getString("name"));
	            System.out.println("Age: " + resultSet.getInt("age"));
	            System.out.println("Branch: " + resultSet.getString("branch"));

	        } else {

	            System.out.println("Student with ID " + id + " not found.");

	        }

	    } catch (Exception e) {

	        System.out.println("Failed to search student.");
	        e.printStackTrace();

	    }
	}
	public void updateStudent(int id, String name, int age, String branch) {

	    String sql = "UPDATE students SET name = ?, age = ?, branch = ? WHERE id = ?";

	    try {
	        Connection connection = DBConnection.getConnection();

	        PreparedStatement statement = connection.prepareStatement(sql);

	        statement.setString(1, name);
	        statement.setInt(2, age);
	        statement.setString(3, branch);
	        statement.setInt(4, id);

	        int rows = statement.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Student updated successfully!");
	        } else {
	            System.out.println("Student with ID " + id + " not found.");
	        }

	    } catch (Exception e) {
	        System.out.println("Failed to update student.");
	        e.printStackTrace();
	    }
	}

    public boolean addStudent(Student student) {

        String sql = "INSERT INTO students (id, name, age, branch) VALUES (?, ?, ?, ?)";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, student.getId());
            statement.setString(2, student.getName());
            statement.setInt(3, student.getAge());
            statement.setString(4, student.getBranch());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
                return true;
            }

        } catch (Exception e) {
            System.out.println("Failed to add student.");
            e.printStackTrace();
        }

        return false;
    }
}