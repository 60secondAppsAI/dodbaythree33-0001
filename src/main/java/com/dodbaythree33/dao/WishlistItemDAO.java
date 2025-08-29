package com.dodbaythree33.dao;

import java.util.List;

import com.dodbaythree33.dao.GenericDAO;
import com.dodbaythree33.domain.WishlistItem;





public interface WishlistItemDAO extends GenericDAO<WishlistItem, Integer> {
  
	List<WishlistItem> findAll();
	






}


