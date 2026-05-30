package com.vcube.CRS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.CRS.Exception.CustomerNotFoundException;
import com.vcube.CRS.model.Customer;
import com.vcube.CRS.repo.CustomerRepository;

@Service
public class CustomerrService  implements CustomerService{

	@Autowired
	CustomerRepository customerRepository;
	
	@Override
	public Customer addCustomer(Customer customer) {
		
		return customerRepository.save(customer);
	}

	@Override
	public List<Customer> getAllCustomers() {
		
		return customerRepository.findAll();
	}

	@Override
	public Customer getCustomerById(Long id) throws CustomerNotFoundException {
		
		return customerRepository.findById(id).orElseThrow(()->new CustomerNotFoundException("customer not found"));
	}

}
