package com.edutech.progressive.dao;
 
import com.edutech.progressive.dto.CustomerAccountInfo;
import com.edutech.progressive.entity.Customers;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
 
import org.springframework.stereotype.Repository;
 
@Repository 
public class CustomerDAOImpl implements CustomerDAO {
 
    @Override
    public List<Customers> getAllCustomers() throws SQLException {
 
        return new ArrayList<>(); 
    }
 
    @Override
    public Customers getCustomerById(int customerId) throws SQLException {
 
        return null;
    }
 
    @Override
    public int addCustomer(Customers customers) throws SQLException {
 
        return -1;
    }
 
    @Override
    public void updateCustomer(Customers customers) throws SQLException {
 
    }
 
    @Override
    public void deleteCustomer(int customerId) throws SQLException {
 
    }
 
    @Override
    public CustomerAccountInfo getCustomerAccountInfo(int customerId) throws SQLException {
 
        return null;
    }
}
 
