package com.dodbaythree33.dao;

import java.util.List;

import com.dodbaythree33.dao.GenericDAO;
import com.dodbaythree33.domain.Review;





public interface ReviewDAO extends GenericDAO<Review, Integer> {
  
	List<Review> findAll();
	






}


