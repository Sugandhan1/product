package com.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.GSTEntity;
import com.service.GSTService;


@RestController
@RequestMapping(value = "/gst")
public class Controller 
{
	@Autowired
	GSTService gs;
	
	@PostMapping(value = "/postall")
	public String postAll(@RequestBody List<GSTEntity> a)
	{
		return gs.postAll(a);
	}
	
	@GetMapping(value = "/getall")
	public List<GSTEntity> getAll()
	{
		return gs.getAll();
	}
	
	@DeleteMapping("/deleteall")
	public String deleteAll()
	{
		return gs.deleteAll();
	}
	
	@GetMapping(value = "/getpercentage/{hsncode}")
	public Integer getPercentage(@PathVariable Integer hsncode)
	{
		return gs.getPercentage(hsncode);
	}
	
}

