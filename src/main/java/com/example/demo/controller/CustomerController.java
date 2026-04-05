package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

	@Autowired
	private CustomerRepository repository;

	@PostMapping("/save")
	public Customer saveCustomer(@RequestBody Customer customer) {
		System.out.println("Entered customerData :: in controller Class ::" + customer);
		return repository.save(customer);
	}

	@GetMapping("getAllCust")
	public List<Customer> getAllCustomers() {
		System.out.println("Started Entered getAllCustomers :: in controller Class ::");
		List<Customer> all = repository.findAll();
	 	System.out.println("Ended  customerData :: in controller Class ::"+ all.toString());
		return all;
	}
}
