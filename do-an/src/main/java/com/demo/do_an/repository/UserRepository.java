package com.demo.do_an.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.do_an.entities.User;

public interface UserRepository extends JpaRepository<User, Long>
{
    User findByEmail(String email);
}