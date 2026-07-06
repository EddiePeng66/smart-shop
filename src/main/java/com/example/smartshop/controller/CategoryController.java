package com.example.smartshop.controller;

import com.example.smartshop.entity.Category;
import com.example.smartshop.mapper.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CategoryController {

    @Autowired
    private CategoryMapper categoryMapper;

    @GetMapping("/categories")
    public String listCategories(Model model) {
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("categoryList", categories);
        return "categoryList";
    }
}