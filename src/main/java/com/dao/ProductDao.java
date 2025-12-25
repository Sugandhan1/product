package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.ProductEntity;
import com.repository.ProductRepository;


@Repository
public class ProductDao 
{
	@Autowired
	ProductRepository pr;
	
	public String postAll(List<ProductEntity> a)
	{
		pr.saveAll(a);
		return "Saved Successfully";
	}

	public List<ProductEntity> getAll() {
		// TODO Auto-generated method stub
		return pr.findAll();
	}
}
