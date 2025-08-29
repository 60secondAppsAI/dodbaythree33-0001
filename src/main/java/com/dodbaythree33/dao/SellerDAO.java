package com.dodbaythree33.dao;

import java.util.List;

import com.dodbaythree33.dao.GenericDAO;
import com.dodbaythree33.domain.Seller;





public interface SellerDAO extends GenericDAO<Seller, Integer> {
  
	List<Seller> findAll();
	






}


