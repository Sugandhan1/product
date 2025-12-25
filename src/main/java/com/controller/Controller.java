package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.ProductEntity;
import com.service.ProductService;


@RestController
@RequestMapping(value = "/product")
public class Controller 
{
	@Autowired
	ProductService ps;
	
	@PostMapping(value = "/postall")
	public String postAll(@RequestBody List<ProductEntity> a)
	{
		return ps.postAll(a);
	}
	
	@GetMapping(value = "/getall")
	public List<ProductEntity> getAll()
	{
		return ps.getAll();
	}
}
