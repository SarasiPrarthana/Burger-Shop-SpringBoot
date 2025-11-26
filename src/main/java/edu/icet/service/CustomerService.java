package edu.icet.service;

import edu.icet.model.entity.Customer;
import edu.icet.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    public void save(Customer customer) {
        customerRepository.save(customer);
    }

    public String getCustomer(String id) {
        return customerRepository.getCustomer(id);
    }
}
