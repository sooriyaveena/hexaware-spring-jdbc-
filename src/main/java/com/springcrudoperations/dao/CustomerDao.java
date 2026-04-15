package com.springcrudoperations.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import com.springcrudoperations.Customer;

public class CustomerDao {

   @Autowired
    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }
    public void addCustomer(Customer c){

        jdbcTemplate.update(
    "INSERT INTO customer VALUES (?, ?, ?, ?)",
    c.getId(),c.getName(),c.getAccountNumber(),c.getBalance());

    System.out.println("New Customer Added");

    }
    public void deleteCustomer(int id){
        jdbcTemplate.update(
            "DELETE FROM CUSTOMER WHERE ID=?",id);
        System.out.println("Customer Deleted");
    };
    public void updateCustomer(Customer c){
        jdbcTemplate.update(
            "UPDATE CUSTOMER SET NAME=?,accountnumber=? where id=?",
            c.getName(),c.getAccountNumber(),c.getId()
        );
        System.out.println("Updated customer info");
    }

   public void deposit(int accNo, double amount) {
    jdbcTemplate.update(
        "UPDATE customer SET balance = balance + ? WHERE accountNumber=?",
        amount, accNo
    );
    System.out.println("Amount Deposited");
}
public void withdraw(int accNo, double amount) {
    jdbcTemplate.update(
        "UPDATE customer SET balance = balance - ? WHERE accountNumber=?",
        amount, accNo
    );
    System.out.println("Amount Withdrawn");
}


public void transfer(int fromAcc, int toAcc, double amount) {
    jdbcTemplate.update(
        "UPDATE customer SET balance = balance - ? WHERE accountNumber=?",
        amount, fromAcc
    );
    jdbcTemplate.update(
        "UPDATE customer SET balance = balance + ? WHERE accountNumber=?",
        amount, toAcc
    );
    System.out.println("Transfer Done");
}

public void showAll() {

    List<Customer> customers = jdbcTemplate.query(
        "SELECT * FROM customer",
        (rs, rowNum) -> new Customer(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getInt("accountNumber"),
            rs.getDouble("balance")
        )
    );

    for (Customer c : customers) {
        System.out.println(
            c.getId() + " " +
            c.getName() + " " +
            c.getAccountNumber() + " " +
            c.getBalance()
        );
    }
}
public void searchCustomer(int accNo) {

    List<Customer> list = jdbcTemplate.query(
        "SELECT * FROM customer WHERE accountNumber=?",
        (rs, rowNum) -> new Customer(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getInt("accountNumber"),
            rs.getDouble("balance")),accNo
    );

    if (list.isEmpty()) {
        System.out.println("Customer Not Found");
    } else {
        Customer c = list.get(0);

        System.out.println(
            c.getId() + " " +
            c.getName() + " " +
            c.getAccountNumber() + " " +
            c.getBalance()
        );
    }
}
}