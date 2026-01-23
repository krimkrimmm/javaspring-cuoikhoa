package com.demo.do_an.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.do_an.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {


}