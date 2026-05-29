package com.demo.lab9.dao;

import com.demo.lab9.entity.Category;

import java.util.List;

public interface CategoryDao {
    List<Category> findAll();
}
