package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.GSTDao;
import com.entity.GSTEntity;


@Service
public class GSTService 
{
	@Autowired
	GSTDao gd;
	
	public String postAll(List<GSTEntity> a)
	{
		return gd.postAll(a);
	}

	public List<GSTEntity> getAll() {
		// TODO Auto-generated method stub
		return gd.getAll();
	}

	public Integer getPercentage(Integer hsncode) {
		// TODO Auto-generated method stub
		return gd.getPercentage(hsncode);
	}

	public String deleteAll() {
		// TODO Auto-generated method stub
		return gd.deleteAll();
	}
}
