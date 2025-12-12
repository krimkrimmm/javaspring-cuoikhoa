package com.demo.do_an.login.service;

import com.demo.do_an.login.data.Database;
import com.demo.do_an.login.entities.User;
import com.demo.do_an.login.enums.Role;
import java.util.Scanner;

public class UserService {
    private static UserService instance;

    private UserService() {
    }
    public static UserService getInstance() {
        if (instance == null){
            instance = new UserService();
            System.out.println("UserService is init new");
        }
        return instance;
    }
    public User login(Scanner scanner){
        System.out.println("Mời b nhập username");
        String username = scanner.nextLine();
        System.out.println("Mời b nhập password");
        String password = scanner.nextLine();
        User user = findUserByUsernameAndPassword(username, password);
        if (user != null){
            return user;
        }
        return null;
    }
    private User findUserByUsernameAndPassword(String username, String password){
        for(User user: Database.users){
            if(user.getUsername().equals(username) && user.getPassword().equals(password)){
                return user;
            }
        }

        return null;
    }
    public boolean register(Scanner scanner){
        System.out.println("Mời b nhập username");
        // TODO validate
        String username = scanner.nextLine();
        System.out.println("Mời b nhập password");
        // TODO validate
        String password = scanner.nextLine();
        // TODO validate

        System.out.println("Mời b nhập email");
        String email = scanner.nextLine();
        // Khi đăng ký, mặc định account là role customer
        User user = new User(username, password, Role.CUSTOMER, email);
        Database.users.add(user);
        System.out.println("Đăng ký thành công");
        return true;
    }
}

