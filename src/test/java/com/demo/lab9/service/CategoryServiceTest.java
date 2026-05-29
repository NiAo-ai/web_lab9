package com.demo.lab9.service;

import com.demo.lab9.entity.Category;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Disabled("Requires a local MySQL lab9_db database with a category table.")
class CategoryServiceTest {
    @Autowired
    private CategoryService service;
    @Test
    void findAll() {
        List<Category> list = service.findAll();
        System.out.println(list);
    }
}

