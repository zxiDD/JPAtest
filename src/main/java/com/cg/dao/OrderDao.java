package com.cg.dao;

import com.abes.entity.Order;
import java.util.List;

public interface OrderDao {
	public boolean addorder(Order order, int custId);
	public Order getorder(int orderId);
	public List<Order> getOrders(String custName);
}