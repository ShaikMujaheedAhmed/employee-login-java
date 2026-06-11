package com.mujaheed.employee.model;

public class Employee {
	private int employeeId;
	private String firstName;
	private String lastName;
	private String date;
	private String emailAddress;
	private String loginPassword;
	public Employee(int employeeId, String firstName, String lastName, String date, String emailAddress,
			String loginPassword) {
		super();
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.date = date;
		this.emailAddress = emailAddress;
		this.loginPassword = loginPassword;
	}
	public Employee() {
		super();
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public String getDate() {
		return date;
	}
	public String getEmailAddress() {
		return emailAddress;
	}
	public String getLoginPassword() {
		return loginPassword;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}
	public void setLoginPassword(String loginPassword) {
		this.loginPassword = loginPassword;
	}
	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", firstName=" + firstName + ", lastName=" + lastName + ", date="
				+ date + ", emailAddress=" + emailAddress + ", loginPassword=" + loginPassword + "]";
	}
	
	
	
	
}
