package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.ProductDao;
import com.entity.ProductEntity;

@Service
public class ProductService 
{
	@Autowired
	ProductDao pd;
	
	public String postAll(List<ProductEntity> a)
	{
		return pd.postAll(a);
	}

	public List<ProductEntity> getAll() {
		// TODO Auto-generated method stub
		return pd.getAll();
	}
}
