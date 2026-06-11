package com.mujaheed.employee.dao;

import java.io.Console;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.mujaheed.employee.model.Employee;
import com.mujaheed.employee.util.DBConnection;

public class EmployeeDAo {
	//public void userLogin(Employee employee) {
	public void userLogin() {	
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter email: ");
		String emailAddress = sc.nextLine();

		System.out.print("Enter password: ");
		try {
			String loginPassword = sc.nextLine();
			DBConnection.loadDriver();
			Connection connection = DBConnection.createConnection();
			
			String sql = "SELECT employee_id, first_name, last_name, date_of_joining ";
			sql += "FROM employee ";
			sql += "WHERE email_address = ?";
			sql += "AND login_password = ?";
			
			PreparedStatement preparedStatement = DBConnection.createPreaparedStatement(connection, sql);
			preparedStatement.setString(1, emailAddress);
			preparedStatement.setString(2, loginPassword);
			
			ResultSet resultSet = DBConnection.createPreparedResultSet(preparedStatement);
			if(resultSet.next()) {
				System.out.println("welcome"+ resultSet.getString(2)+" "+resultSet.getString(3)+" ");
			}else {
				System.out.println("Invalid access");
			}
			
			DBConnection.closeResultSet(resultSet);
			DBConnection.closeStatement(preparedStatement);
			DBConnection.closeConnection(connection);
			
			
		}catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
			
		
		
		
	}
}
