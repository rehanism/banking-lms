package com.banking.lms.customer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.lms.customer.dto.CustomerRequest;
import com.banking.lms.customer.dto.CustomerResponse;
import com.banking.lms.customer.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
	
	private final CustomerService customerService;
	
	public CustomerController(CustomerService customerService) {
		
		this.customerService=customerService;
		
	}
	
	@PostMapping
	public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequest request) {
		
		CustomerResponse customerResponse = customerService.createCustomer(request);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(customerResponse);
		
	}
	
	@GetMapping
	public ResponseEntity<List<CustomerResponse>> getAllCustomers(){
		
		return ResponseEntity.ok(customerService.getAllCustomers());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id)
	{
		return ResponseEntity.ok(customerService.getCustomerById(id));
	}

}
