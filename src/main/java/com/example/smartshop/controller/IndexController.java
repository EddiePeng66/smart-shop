package com.example.smartshop.controller;

import com.example.smartshop.mapper.CategoryMapper;
import com.example.smartshop.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    @GetMapping("/")
    public String index(Model model) {
        // 统计商品总数
        int productCount = productMapper.countAll();
        // 统计分类总数
        int categoryCount = categoryMapper.countAll();
        // 计算总页数（假设每页3条）
        int totalPages = (int) Math.ceil(productCount / 3.0);

        // 把数据传递给页面
        model.addAttribute("productCount", productCount);
        model.addAttribute("categoryCount", categoryCount);
        model.addAttribute("totalPages", totalPages);

        return "index";
    }
}