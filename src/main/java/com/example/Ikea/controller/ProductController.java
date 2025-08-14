package com.example.Ikea.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ikea.entity.Customer;
import com.example.Ikea.entity.Product;
import com.example.Ikea.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@GetMapping
	public List<Product> getAllProducts(){
		return productService.getAllProducts();
		
	}
	
	@PostMapping
	public Product createProduct(@RequestBody Product product){
		return productService.saveProductDetails(product);
	}
	
	@GetMapping("/{id}")
	public Product getProduct(@PathVariable Integer id){
		return productService.getProductById(id);
		
	}

}
