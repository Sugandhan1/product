package com.resttemplatecontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.entity.PojoProduct;

@RestController
@RequestMapping("/useproduct")
public class RestTemplateController 
{
	@Autowired
	RestTemplate rt;
	
	@GetMapping("/getproduct")
	public List<PojoProduct> getProduct() 
	{
		String url1 = "http://localhost:8084/product/getall";
		String url2 = "http://localhost:8085/gst/getpercentage/";
		
		List<PojoProduct> list = rt.exchange(url1, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoProduct>>() {}).getBody();
		
		list.forEach(x->{
			int a = rt.exchange(url2+x.getHsncode(), HttpMethod.GET, null, Integer.class).getBody();
			x.setPrice(x.getPrice()+(x.getPrice()*a/100));
		});
		
		return list;
	}
}
