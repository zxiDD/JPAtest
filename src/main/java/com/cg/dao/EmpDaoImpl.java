package com.cg.dao;

import java.util.List;

import com.abes.entity.Dept;
import com.abes.entity.Emp;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class EmpDaoImpl implements EmpDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("abes");

	@Override
	public boolean insertEmp(Emp emp, int deptId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		
		//storing Foreign key in employee table
		Dept dept = em.find(Dept.class, deptId);
		emp.setDept(dept);
		em.merge(emp);
		tx.commit();
		em.close();
		return true;
	}

	@Override
	public Emp getEmp(int empId) {
		EntityManager em = emf.createEntityManager();
		Emp emp = em.find(Emp.class, empId);
		em.close();
		return emp;
	}

	@Override
	public List<Emp> getEmployee(String deptName) {
		EntityManager em=emf.createEntityManager();
		String jpql="from Emp e inner join fetch e.dept d where d.deptName=?1";
		TypedQuery<Emp> cq=em.createQuery(jpql,Emp.class);
		cq.setParameter(1, deptName);
		List<Emp> lst=cq.getResultList();
		em.close();
		return lst;
	}
}










