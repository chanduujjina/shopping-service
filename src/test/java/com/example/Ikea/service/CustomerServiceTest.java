package com.example.Ikea.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.Ikea.entity.Customer;
import com.example.Ikea.entity.Product;
import com.example.Ikea.repo.CustomerRepository;
import com.example.Ikea.repo.ProductRepository;

public class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    void testSaveCustomerDetails_PositiveCase() {
        // Arrange
        Customer customer = new Customer();
        customer.setId(1);
        customer.setName("John Doe");

        when(customerRepository.save(customer)).thenReturn(customer);

        // Act
        Customer savedCustomer = customerService.saveCustomerDetails(customer);

        // Assert
        assertNotNull(savedCustomer);
        assertEquals(1, savedCustomer.getId());
        assertEquals("John Doe", savedCustomer.getName());
        verify(customerRepository).save(customer);
    }

    @Test
    void testSaveListOfCustomerDetails_PositiveCase() {
        // Arrange
        Customer customer1 = new Customer();
        customer1.setId(1);
        customer1.setName("John Doe");

        Customer customer2 = new Customer();
        customer2.setId(2);
        customer2.setName("Jane Doe");

        List<Customer> customers = Arrays.asList(customer1, customer2);

        when(customerRepository.saveAll(customers)).thenReturn(customers);

        // Act
        List<Customer> savedCustomers = customerService.saveListOfCustomerDetails(customers);

        // Assert
        assertNotNull(savedCustomers);
        assertEquals(2, savedCustomers.size());
        assertEquals("John Doe", savedCustomers.get(0).getName());
        assertEquals("Jane Doe", savedCustomers.get(1).getName());
        verify(customerRepository).saveAll(customers);
    }

    @Test
    void testGetCustomerById_PositiveCase() {
        // Arrange
        Customer customer = new Customer();
        customer.setId(1);
        customer.setName("John Doe");

        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));

        // Act
        Customer retrievedCustomer = customerService.getCustomerById(1);

        // Assert
        assertNotNull(retrievedCustomer);
        assertEquals(1, retrievedCustomer.getId());
        assertEquals("John Doe", retrievedCustomer.getName());
        verify(customerRepository).findById(1);
    }

    @Test
    void testGetCustomerById_NegativeCase_CustomerNotFound() {
        // Arrange
        when(customerRepository.findById(1)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            customerService.getCustomerById(1);
        });
        assertEquals("Customer not found", exception.getMessage());
        verify(customerRepository).findById(1);
    }


    @Test
    void testPurchasedProduct_PositiveCase() {
        // Arrange
        Customer customer = new Customer();
        customer.setId(1);
        customer.setPurchasedItems(null);

        Product product = new Product();
        product.setProductId(1);
        product.setName("Chair");
        product.setQuantity(10);

        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1)).thenReturn(Optional.of(product));
        when(customerRepository.save(any(Customer.class))).thenReturn(customer);

        // Act
        Customer updatedCustomer = customerService.purchasedProduct(1, 1, 2);

        // Assert
        assertNotNull(updatedCustomer);
        assertEquals(1, updatedCustomer.getPurchasedItems().size());
        assertEquals("Chair", updatedCustomer.getPurchasedItems().get(0).getProductName());
        assertEquals(8, product.getQuantity()); // Ensure product quantity is updated
        verify(productRepository).save(product);
        verify(customerRepository).save(customer);
    }

    @Test
    void testPurchasedProduct_NegativeCase_CustomerNotFound() {
        // Arrange
        when(customerRepository.findById(1)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            customerService.purchasedProduct(1, 1, 2);
        });
        assertEquals("Customer not found", exception.getMessage());
    }

    @Test
    void testPurchasedProduct_NegativeCase_ProductNotFound() {
        // Arrange
        Customer customer = new Customer();
        customer.setId(1);

        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            customerService.purchasedProduct(1, 1, 2);
        });
        assertEquals("Product not found", exception.getMessage());
    }

    @Test
    void testPurchasedProduct_NegativeCase_InsufficientStock() {
        // Arrange
        Customer customer = new Customer();
        customer.setId(1);

        Product product = new Product();
        product.setProductId(1);
        product.setName("Chair");
        product.setQuantity(1);

        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1)).thenReturn(Optional.of(product));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            customerService.purchasedProduct(1, 1, 2);
        });
        assertEquals("Not enough stock available for product: Chair", exception.getMessage());
    }
}

