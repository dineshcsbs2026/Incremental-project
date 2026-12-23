package com.edutech.progressive.service.impl;

import com.edutech.progressive.dao.CustomerDAO;
import com.edutech.progressive.entity.Customers;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service 
public class CustomerServiceImpl {

    @Autowired 
    private CustomerDAO customerDAO; 

    @Autowired 
    public CustomerServiceImpl(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }

    // Retrieves all customers from the DAO
    public List<Customers> getAllCustomers() throws SQLException {
        return customerDAO.getAllCustomers();
    }

    // Retrieves a specific customer by ID from the DAO
    public Customers getCustomerById(int customerId) throws SQLException {
        return customerDAO.getCustomerById(customerId);
    }

    // Adds a new customer and returns the generated ID
    public int addCustomer(Customers customers) throws SQLException {
        return customerDAO.addCustomer(customers);
    }

    // Updates an existing customer's details
    public void updateCustomer(Customers customers) throws SQLException {
        customerDAO.updateCustomer(customers);
    }

    // Deletes a customer by their ID
    public void deleteCustomer(int customerId) throws SQLException {
        customerDAO.deleteCustomer(customerId);
    }

    // Retrieves all customers and sorts them by name
    public List<Customers> getAllCustomersSortedByName() throws SQLException {
        List<Customers> customers = customerDAO.getAllCustomers();
        // Assuming Customers class implements Comparable as done in Day 5
        java.util.Collections.sort(customers);
        return customers;
    }
}