package com.example.Ikea.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ikea.entity.Customer;
import com.example.Ikea.entity.Product;
import com.example.Ikea.entity.PurchasedItem;
import com.example.Ikea.repo.CustomerRepository;
import com.example.Ikea.repo.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	public List<Customer> getAllCustomers(){
		return customerRepository.findAll();
		
	}
	
	public Customer saveCustomerDetails(Customer customer){
		return customerRepository.save(customer);
		
	}
	
	public List<Customer> saveListOfCustomerDetails(List<Customer> customers){
		return customerRepository.saveAll(customers);
		
	}
	
	public Customer getCustomerById(Integer Id){
		return customerRepository.findById(Id).orElseThrow(()-> new RuntimeException("Customer not found"));
		
	}
	
	@Transactional  //ACID
	public Customer purchasedProduct(Integer customerId, Integer productId, int quantity) {
		
		Customer customer = customerRepository.findById(customerId).orElseThrow(()-> new RuntimeException("Customer not found"));
		
		Product product = productRepository.findById(productId).orElseThrow(()-> new RuntimeException("Product not found"));
		
		if(product.getQuantity() < quantity) {
			throw new RuntimeException("Not enough stock available for product: " + product.getName());
		}
		product.setQuantity(product.getQuantity()- quantity);
		productRepository.save(product);
		
		PurchasedItem purchasedItem = new PurchasedItem();
		purchasedItem.setProductId(productId);
		purchasedItem.setProductName(product.getName());
		purchasedItem.setPurchasedQuantity(quantity);
		if(customer.getPurchasedItems() == null) {
			customer.setPurchasedItems(new ArrayList<>());
		}
		customer.getPurchasedItems().add(purchasedItem);	
		return customerRepository.save(customer);
		
	}

}
