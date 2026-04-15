package com.springcrudoperations.service;



import com.springcrudoperations.Customer;
import com.springcrudoperations.dao.CustomerDao;

public class CustomerService {

    private CustomerDao dao;

    public void setDao(CustomerDao dao) {
        this.dao = dao;
    }

    public void addCustomer(Customer c) {
        dao.addCustomer(c);
    }

    public void deposit(int accNo, double amount) {
        dao.deposit(accNo, amount);
    }

    public void withdraw(int accNo, double amount) {
        dao.withdraw(accNo, amount);
    }

    public void transfer(int fromAcc, int toAcc, double amount) {
        dao.transfer(fromAcc, toAcc, amount);
    }

    public void showAll() {
        dao.showAll();
    }

    public void searchCustomer(int accNo) {
        dao.searchCustomer(accNo);
    }
}