package com.mujaheed.employee.program;

import com.mujaheed.employee.dao.EmployeeDAo;
import com.mujaheed.employee.model.Employee;

public class MainProgram {

	public static void main(String[] args) {
		Employee employee = new Employee();
		EmployeeDAo employeeDao = new EmployeeDAo();
		
		employeeDao.userLogin();
	}

}
