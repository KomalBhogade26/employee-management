package com.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

	private static String driverClass = "com.mysql.cj.jdbc.Driver";
	private static String databaseURL = "jdbc:mysql://localhost:3306/";
	private static String dataBaseName = "komal";
	private static String dataBaseUserName = "root";
	private static String dataBasePassword = "root";
	private static Connection connection = null;
	private static Statement statement = null;
	private static ResultSet resultSet = null;

	private void closeConnection() {
		try {
			if (resultSet != null)
				resultSet.close();

			if (statement != null)
				statement.close();

			if (connection != null)
				connection.close();

		} catch (SQLException e) {
			System.out.println(e);
		}
	}

	private void openConnection() {
		try {
			Class.forName(driverClass);
			connection = DriverManager.getConnection(databaseURL + dataBaseName, dataBaseUserName, dataBasePassword);
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		} catch (SQLException e) {
			System.out.println(e);
		}

	}

	public void insertEmployeeData(Employee employee) {
		String query = "insert into employee values(?,?,?,?,?)";
		try {
			openConnection();
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, employee.getId());
			ps.setString(2, employee.getName());
			ps.setInt(3, employee.getAge());
			ps.setString(4, employee.getDepartment());
			ps.setDouble(5, employee.getSalary());
			int row = ps.executeUpdate();
			if (row > 0)
				System.out.println(" Employee data added successfully");
			if(row<0)
				System.out.println("Employee data not added successfully");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	public void UpdateEmployee(Employee employee) {
		String query = "UPDATE employee SET name=?,age=?,department=?,salary=? WHERE id=?";
		try {
			openConnection();
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, employee.getName());
			ps.setInt(2, employee.getAge());
			ps.setString(3, employee.getDepartment());
			ps.setDouble(4, employee.getSalary());
			ps.setInt(5, employee.getId());
			int row = ps.executeUpdate();
			if (row > 0)
				System.out.println(" Employee data updated successfully");

		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}

	}

	public void getEmployeeData() {
		String query = "select* from employee";
		try {
			openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(query);

			while (resultSet.next()) {
				System.out.println("--------------");
				System.out.println("ID:" + resultSet.getInt(1));
				System.out.println("Name:" + resultSet.getString(2));
				System.out.println("Age:" + resultSet.getInt(3));
				System.out.println("Department:" + resultSet.getString(4));
				System.out.println("Salary:" + resultSet.getString(5));
			}
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}

	}

	public void deleteEmployeeData(int id) {
		String s = "DELETE FROM employee WHERE id=" + id;
		try {
			openConnection();
			PreparedStatement ps = connection.prepareStatement(s);
			int row = ps.executeUpdate();
			if(row>0)
			System.out.println("Employee Deleted..!!");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}

	}

	public void getEmployeeDataByEmployeeID(int id) {
		String query = "Select* from employee where id=?";
		try {
			openConnection();
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, id);
			resultSet = ps.executeQuery();
			while (resultSet.next()) {
				System.out.println("--------------");
				System.out.println("ID:" + resultSet.getInt(1));
				System.out.println("Name:" + resultSet.getString(2));
				System.out.println("Age:" + resultSet.getInt(3));
				System.out.println("Department:" + resultSet.getString(4));
				System.out.println("Salary:" + resultSet.getString(5));
			}
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}

	}

}
