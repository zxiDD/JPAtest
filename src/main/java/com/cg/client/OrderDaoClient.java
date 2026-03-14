package com.cg.client;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.abes.entity.Order;
import com.cg.dao.OrderDao;
import com.cg.dao.OrderDaoImpl;

public class OrderDaoClient {
	static OrderDao dao = new OrderDaoImpl();
    static Scanner scan = new Scanner(System.in);
        
	public static void main(String[] args) {
		String opt = null;
		do {
			System.out.println("1-ADD, 2--VIEW BY ORDER ID, 3--VIEW BY CUSTOMER NAME");
			int mtype = scan.nextInt();
			processMenu(mtype);
			System.out.println("press y to continue");
			opt=scan.next();
		}while(opt.equalsIgnoreCase("y"));
	}
	
	public static void processMenu(int mtype) {
		switch(mtype) {
		case 1:
			addOrder();
			break;
		case 2:
			viewOrderByOrderID();
			break;
		case 3:
			viewOrdersByCustName();
			break;
		default:
			System.out.println("Invalid option");
		}
	}

	public static void addOrder() {
		System.out.println("enter order amount: ");
		Double orderAmt = scan.nextDouble();
		System.out.println("enter order date(d-M-yyyy): ");
		String orderDate = scan.next();
		System.out.println("enter the customer id: ");
		int custId = scan.nextInt();
		
		Order ord = new Order();
		ord.setOrderAmt(orderAmt);
		ord.setOrderDate(LocalDate.parse(orderDate, DateTimeFormatter.ofPattern("d-M-yyyy")));
		
		try {
			dao.addorder(ord, custId);
			System.out.println("order added successfully");
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public static void viewOrderByOrderID() {
		System.out.println("enter order id: ");
		int orderId = scan.nextInt();
		Order ord = dao.getorder(orderId);
		System.out.println(ord);
	}
	
	public static void viewOrdersByCustName() {
		System.out.println("enter customer name: ");
		String custName = scan.next();
		List<Order> lst = dao.getOrders(custName);
		lst.forEach(System.out::println);
	}
}
