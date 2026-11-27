package fr.insa.ms.StudentManagementMS.service;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fr.insa.ms.StudentManagementMS.model.Customer;
import fr.insa.ms.StudentManagementMS.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;
	
		
    public CustomerService(CustomerRepository c) {
    	this.customerRepository = c;    
    }
    
	public Customer createCustomer(Customer customer) {
	  return customerRepository.save(customer);
	}
	
	public void updateCustomerUsername(Long userId, String name) {
		customerRepository.setCustomerNameById(name, userId);
	}

	public void updateCustomerSurname(Long userId, String surname) {
		customerRepository.setCustomerSurnameById(surname, userId);
	}
	
	public void deleteCustomer(Long userId) {
		customerRepository.deleteById(userId);
	}
	
	public List<Customer> getAllCustomers() {
		// TODO Auto-generated method stub
		return customerRepository.findAll();
	}

	public Customer getCustomerById(Long id) {
		// TODO Auto-generated method stub
		return customerRepository.getById(id);
	}
}
