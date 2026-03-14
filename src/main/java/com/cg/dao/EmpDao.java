package com.cg.dao;

import java.util.List;

import com.abes.entity.Emp;

public interface EmpDao {

	public boolean insertEmp(Emp emp, int deptId);
	public Emp getEmp(int empId);
	public List<Emp> getEmployee(String deptName);
}
