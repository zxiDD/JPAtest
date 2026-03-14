package com.cg.dao;

import java.util.List;
import java.util.Optional;

import com.abes.entity.Customer;
import com.abes.entity.Order;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class OrderDaoImpl implements OrderDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("abes");

	@Override
	public boolean addorder(Order order, int custId) {
		// TODO Auto-generated method stub
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		Customer cust = em.find(Customer.class, custId);
		Optional<Customer> opt = Optional.ofNullable(cust);
		if(opt.isEmpty()) {
			System.out.println("customer not found");
			return false;
		}
		order.setOrderAmt(order.getOrderAmt());
		order.setOrderDate(order.getOrderDate());
		order.setCust(cust);
		em.merge(order);
		tx.commit();
		em.close();
		return true;
	}

	@Override
	public Order getorder(int orderId) {
		// TODO Auto-generated method stub
		EntityManager em = emf.createEntityManager();
		Order order = em.find(Order.class, orderId);
		Optional<Order> opt = Optional.ofNullable(order);
		if(opt.isEmpty()) {
			System.out.println("order not found");
			return null;
		}
		em.close();
		return order;
	}

	@Override
	public List<Order> getOrders(String custName) {
		// TODO Auto-generated method stub
		EntityManager em = emf.createEntityManager();
		String jpql = "from Order o inner join fetch o.cust c where c.custName=:cname";
		TypedQuery<Order> qry = em.createQuery(jpql, Order.class);
		qry.setParameter("cname", custName);
		List<Order> lst = qry.getResultList();
		if(lst.isEmpty()) {
			System.out.println("no orders found");
			return null;
		}
		return lst;
	}
}
