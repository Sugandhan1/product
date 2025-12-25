package com.dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.GSTEntity;
import com.repository.GSTRepository;

@Repository
public class GSTDao
{
	@Autowired
	GSTRepository gr;
	
	@Autowired 
	JpaRepository<GSTEntity,Integer> jpar;
	
	public String postAll(List<GSTEntity> a)
	{
		gr.saveAll(a);
		return "Saved Successfully";
	}

	public List<GSTEntity> getAll() 
	{
		// TODO Auto-generated method stub
		return gr.findAll();
	}

	public Integer getPercentage(Integer hsncode)
	{
		// TODO Auto-generated method stub
		return gr.getPercentage(hsncode);
	}

	public String deleteAll() {
		// TODO Auto-generated method stub
		gr.deleteAll();
		return "All deleted successfully";
	}

	
}
