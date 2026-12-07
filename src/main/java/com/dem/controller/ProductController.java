package com.dem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dem.model.Product;
import com.dem.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	private ProductService productService;

	@GetMapping(value = "/getProduct", produces = { "application/json" })
	public Product getProductById(@RequestParam Integer pid) {
		return productService.findProductById(pid);
	}
}
