package vn.iotstar.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import vn.iotstar.model.Customer;
@RestController
@EnableMethodSecurity(prePostEnabled = true) 
public class CustomerController {

    final private List<Customer> customers = List.of(
        Customer.builder().id("001").name("Tran Thi Nhu Quynh").email("quynh@gmail.com").build(),
        Customer.builder().id("002").name("Nguyen Van A").email("aaa@gmail.com").build()
    );

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("Hello is Guest");
    }

    @GetMapping("/customer/all")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(this.customers);
    }

    @GetMapping("/customer/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") String id) {
        List<Customer> customers = this.customers.stream()
                .filter(c -> c.getId().equals(id))
                .toList();
        return ResponseEntity.ok(customers.get(0));
    }
    
   
}

