package com.test;

import java.util.Scanner;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Employee extends Person {
	private int id;
	private double salary;
	private String department;

	public static Scanner sc = new Scanner(System.in);

	public void acceptData() {
		System.out.println("Enter your Id");
		setId(sc.nextInt());
		System.out.println("Enter your name");
		setName(sc.next());
		System.out.println("Enter your age");
		setAge(sc.nextInt());
		System.out.println("Enter your department");
		setDepartment(sc.next());
		System.out.println("Enter your salary");
		setSalary(sc.nextDouble());

	}
	public void UpdateEmployeeData() {
		
		System.out.println("Enter employee Id which you want to update ");
		setId(sc.nextInt());
		System.out.println("Enter your updated name");
		setName(sc.next());
		System.out.println("Enter your updated age");
		setAge(sc.nextInt());
		System.out.println("Enter your updated department");
		setDepartment(sc.next());
		System.out.println("Enter your updated salary");
		setSalary(sc.nextDouble());
	}
	
	public void deleteEmployeeData() {
		System.out.println(" Which employee you want to delete plz enter EmployeeId");
		setId(sc.nextInt());
	}
	
	public void getEmployeeDataByEmployeeID() {
		System.out.println("Enter the employee Id:- ");
		setId(sc.nextInt());
	}
	
	

}
