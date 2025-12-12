package com.demo.do_an.libraries.service;

import com.demo.do_an.libraries.entities.Admin;
import com.demo.do_an.libraries.entities.Customer;
import java.util.ArrayList;
import java.util.List;

public class AdminService {
    private List<Customer> users = new ArrayList<>();

    public void viewUsers() {
        for (Customer user : users) {
            System.out.println("User: " + user.getName());
        }
    }
    public void createLibrarianAccount(Customer user)
    {
        users.add(user);
        System.out.println("Tài khoản thủ thư được tạo cho " + user.getName());
    }

    public void lockUserAccount(String email) {
        users.removeIf(user -> user.getEmail().equals(email));
        System.out.println("Tài khoản người dùng bị khóa.");
    }
}



