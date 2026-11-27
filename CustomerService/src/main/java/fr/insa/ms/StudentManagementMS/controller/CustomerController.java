package fr.insa.ms.StudentManagementMS.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.insa.ms.StudentManagementMS.model.Customer;
import fr.insa.ms.StudentManagementMS.service.CustomerService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")

public class CustomerController {

    private final CustomerService orderService;
    
    public CustomerController(CustomerService orderService) {
        this.orderService = orderService;
    }
    
    @PostMapping("/customers")
    public ResponseEntity<Customer> createCustomer(
            @RequestBody Customer customer) {

        return ResponseEntity.ok(
            orderService.createCustomer(customer)
        );
    }
    
    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {

        return ResponseEntity.ok(
            orderService.getAllCustomers()
        );
    }
    
    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {

        return ResponseEntity.ok(
            orderService.getCustomerById(id)
        );
    }
    
    @PutMapping("/customers/{id}/name")
    public ResponseEntity<Void> updateCustomerName(
            @PathVariable Long id,
            @RequestBody String name) {

        orderService.updateCustomerUsername(id, name);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/customers/{id}/surname")
    public ResponseEntity<Void> updateCustomerSurname(
            @PathVariable Long id,
            @RequestBody String surname) {

        orderService.updateCustomerSurname(id, surname);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable Long id) {

        orderService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}