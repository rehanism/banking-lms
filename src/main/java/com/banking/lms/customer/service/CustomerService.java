package com.banking.lms.customer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.banking.lms.common.exception.ResourceNotFoundException;
import com.banking.lms.customer.dto.CustomerRequest;
import com.banking.lms.customer.dto.CustomerResponse;
import com.banking.lms.customer.entity.Customer;
import com.banking.lms.customer.repository.CustomerRepository;

@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;
	
	
	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository=customerRepository;
	}
	
	public CustomerResponse createCustomer(CustomerRequest request) {
		
		if (customerRepository.existsByEmail(request.email())) {
		    throw new IllegalArgumentException("Email already registered");
		}
		
		Customer customer = new Customer();
		
		customer.setFirst_name(request.firstName());
		customer.setLast_name(request.lastName());
		customer.setEmail(request.email());
        customer.setPhone(request.phone());
        
        Customer savedCustomer = customerRepository.save(customer);
        
        return new CustomerResponse(
        		savedCustomer.getId(),
                savedCustomer.getFirst_name(),
                savedCustomer.getLast_name(),
                savedCustomer.getEmail(),
                savedCustomer.getPhone(),
                savedCustomer.getCreatedAt());
		
		
	}
	
	public List<CustomerResponse> getAllCustomers(){
		
		return customerRepository.findAll().stream().map(this::mapToResponse).toList();
	}
	
	public CustomerResponse getCustomerById(Long id) throws ResourceNotFoundException {
		Customer customer = customerRepository.findById(id).
				orElseThrow(() ->
		        new ResourceNotFoundException(
		                "Customer not found with id: " + id));
				
		return mapToResponse(customer);
	}
	
	private CustomerResponse mapToResponse(Customer customer) {
		return new CustomerResponse (
				customer.getId(),
				customer.getFirst_name(),
				customer.getLast_name(),
				customer.getEmail(),
				customer.getPhone(),
				customer.getCreatedAt());
	}

}
