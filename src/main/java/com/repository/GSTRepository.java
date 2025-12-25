package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.entity.GSTEntity;


public interface GSTRepository extends JpaRepository<GSTEntity,Integer>
{
	@Query("SELECT g.percentage FROM GSTEntity g where g.hsncode=?1")
	public Integer getPercentage(Integer hsncode);
	
}
