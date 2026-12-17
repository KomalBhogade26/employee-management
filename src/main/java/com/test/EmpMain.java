package com.test;

import java.util.Scanner;

public class EmpMain {

	public static void main(String[] args) {
		DatabaseConnection dc = new DatabaseConnection();
		Employee em = new Employee();

		Scanner sc = new Scanner(System.in);
		System.out.println("Select your option:");
		System.out.println("1. Add Employee");
		System.out.println("2. Update Employee");
		System.out.println("3. Read Employee");
		System.out.println("4. Delete Employees");
		System.out.println("5. Get data by Employee Id");
		int choice = sc.nextInt();
		sc.nextLine();

		switch (choice) {

		case 1:
			em.acceptData();
			dc.insertEmployeeData(em);

			break;
		case 2:
			em.UpdateEmployeeData();
			dc.UpdateEmployee(em);
			break;

		case 3:
			dc.getEmployeeData();
			break;
			
		case 4:
			em.deleteEmployeeData();
			dc.deleteEmployeeData(em.getId());
			break;
			
		case 5:
			em.getEmployeeDataByEmployeeID();
			dc.getEmployeeDataByEmployeeID(em.getId());
			break;
		default:
			System.out.println("Invalid  choice!");
		}

	}

}
