package com.dem.service;

import org.springframework.stereotype.Service;

import com.dem.exeptions.NoProductFoundException;
import com.dem.model.Product;

@Service
public class ProductServiceImpl implements ProductService {

	@Override
	public Product findProductById(Integer pid) {
		if (pid == 101) {
			return new Product(101, "Keyboard", 800.0);
		} else {
			throw new NoProductFoundException("No product found");
		}
	}

}
