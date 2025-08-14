package com.example.Ikea.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Ikea.entity.Customer;
import com.example.Ikea.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
