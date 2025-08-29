package com.dodbaythree33.dao;

import java.util.List;

import com.dodbaythree33.dao.GenericDAO;
import com.dodbaythree33.domain.OrderItem;





public interface OrderItemDAO extends GenericDAO<OrderItem, Integer> {
  
	List<OrderItem> findAll();
	






}


