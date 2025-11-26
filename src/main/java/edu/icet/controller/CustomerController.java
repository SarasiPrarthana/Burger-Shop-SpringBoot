package edu.icet.controller;


import edu.icet.model.entity.Customer;
import edu.icet.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("Customer")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("add/customer")
    public void addCustomer(@RequestBody Customer customer){
        customerService.save(customer);
    }

    @GetMapping("/get/customer/{id}")
    public String testAPI(@PathVariable String id){
        return customerService.getCustomer(id);
    }

    @PostMapping("/save")
    public void save(@RequestBody Customer customer){
        customerService.save(customer);
    }
}
