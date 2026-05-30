package com.vcube.CRS.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.CRS.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {

}
