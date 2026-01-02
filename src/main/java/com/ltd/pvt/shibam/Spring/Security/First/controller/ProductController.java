package com.ltd.pvt.shibam.Spring.Security.First.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
//@RequestMapping("/product")
public class ProductController {

	
	
	private record Product(Integer id,String name,Double price) {
		
	}
	
	List<Product>products=new ArrayList<>(
			List.of(
					new Product(1, "Dell", 1200.23),
					new Product(2, "Redmi", 1234.89)
			       )
			);
	
	@GetMapping()
	public List<Product>getProduct(){
		return products;
	}
	
//	@PostMapping()
//	public Product addProduct(@RequestBody Product product) {
//		products.add(product);
//		return product;
//	}
	@GetMapping("/csrf-token")
	public CsrfToken getToken(HttpServletRequest http) {
		return (CsrfToken) http.getAttribute("_csrf");
	}
}
