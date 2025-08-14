package com.example.Ikea.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ikea.entity.Customer;
import com.example.Ikea.entity.Product;
import com.example.Ikea.repo.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	public Product saveProductDetails(Product product){
		return productRepository.save(product);
	}
	
	public Product getProductById(Integer Id){
		return productRepository.findById(Id).orElseThrow(()-> new RuntimeException("Product not found"));
		
	}
}
