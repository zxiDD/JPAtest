package com.cg.client;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.cg.dao.EmpDao;
import com.cg.dao.EmpDaoImpl;
import com.abes.entity.Emp;


public class DaoClient {

	static EmpDao dao = new EmpDaoImpl();
	static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
			
		String opt = null;
		do {
			System.out.println("1-ADD, 2--VIEW BY ID, 3--VIEW BY DEPT");
			int mtype = scan.nextInt();
			processMenu(mtype);
			System.out.println("press y to continue");
			opt = scan.next();
		} while (opt.equalsIgnoreCase("y"));

	}

	public static void processMenu(int mtype) {
		switch (mtype) {
		case 1:
			addEmployee();
			break;
		case 2:
			viewById();
			break;
		case 3:
			viewByDept();
			break;
		default:
			System.out.println("invalid option");
		}
	}

	public static void addEmployee() {
		System.out.println("Enter the Emp ID ");
		int eid = scan.nextInt();
		System.out.println("Enter the Emp name ");
		String ename = scan.next();
		System.out.println("Enter the Emp salary ");
		double sal = scan.nextDouble();
		System.out.println("Enter the Emp dept id ");
		int deptId = scan.nextInt();
		System.out.println("Enter the Emp doj (format: d-M-yyyy)");
		String doj = scan.next();

		Emp emp = new Emp();
		emp.setEmpId(eid);
		emp.setEmpName(ename);
		emp.setEmpSal(sal);
		emp.setEmpDoj(LocalDate.parse(doj, DateTimeFormatter.ofPattern("d-M-yyyy")));
        
		try {
			dao.insertEmp(emp, deptId);
			System.out.println("Employee added successfully.");
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
	}

	public static void viewById() {
		System.out.println("Enter the Emp ID ");
		int eid = scan.nextInt();
		Emp emp = dao.getEmp(eid);
		System.out.println(emp);
	}

	public static void viewByDept() {
		System.out.println("Enter the dept name ");
		String dept = scan.next();
		List<Emp> lst = dao.getEmployee(dept);
		lst.forEach(System.out::println);
	}
}
