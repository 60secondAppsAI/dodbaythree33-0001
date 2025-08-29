package com.dodbaythree33.dao;

import java.util.List;

import com.dodbaythree33.dao.GenericDAO;
import com.dodbaythree33.domain.Auction;





public interface AuctionDAO extends GenericDAO<Auction, Integer> {
  
	List<Auction> findAll();
	






}


