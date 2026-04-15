package com.springcrudoperations;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcrudoperations.dao.CustomerDao;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

        // Correct bean ID
        CustomerDao dao =
                context.getBean("dao", CustomerDao.class);

        Scanner s = new Scanner(System.in);

        while (true) {

            System.out.println("Choose the option:");
            System.out.println("1. Add Customer");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Show All Customers");
            System.out.println("6. Search Customer");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = s.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = s.nextInt();

                    System.out.print("Enter Name: ");
                    String name = s.next();

                    System.out.print("Enter Account Number: ");
                    int accNo = s.nextInt();

                    System.out.print("Enter Balance: ");
                    double balance = s.nextDouble();

                    Customer c = new Customer(id, name, accNo, balance);
                    dao.addCustomer(c);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int dAcc = s.nextInt();

                    System.out.print("Enter Amount: ");
                    double dAmt = s.nextDouble();

                    dao.deposit(dAcc, dAmt);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int wAcc = s.nextInt();

                    System.out.print("Enter Amount: ");
                    double wAmt = s.nextDouble();

                    dao.withdraw(wAcc, wAmt);
                    break;

                case 4:
                    System.out.print("From Account: ");
                    int fromAcc = s.nextInt();

                    System.out.print("To Account: ");
                    int toAcc = s.nextInt();

                    System.out.print("Enter Amount: ");
                    double tAmt = s.nextDouble();

                    dao.transfer(fromAcc, toAcc, tAmt);
                    break;

                case 5:
                    dao.showAll();
                    break;

                case 6:
                    System.out.print("Enter Account Number: ");
                    int sAcc = s.nextInt();

                    dao.searchCustomer(sAcc);
                    break;

                case 7:
                    System.out.println("Exit");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}