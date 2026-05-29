package com.demo.lab9.controller;


import com.demo.lab9.entity.Category;
import com.demo.lab9.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @RequestMapping(value = "/view")
    public String viewCategory(Model model) {
        List<Category> list = categoryService.findAll();
        model.addAttribute("category", list);
        return "main";
    }
}