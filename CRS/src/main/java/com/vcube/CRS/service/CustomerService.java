package com.vcube.CRS.service;

import java.util.List;

import com.vcube.CRS.Exception.CustomerNotFoundException;
import com.vcube.CRS.model.Customer;

public interface CustomerService {
	
	Customer addCustomer(Customer customer);
	
	List<Customer> getAllCustomers();
	
	Customer getCustomerById(Long id) throws CustomerNotFoundException;

}
