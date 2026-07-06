package com.example.smartshop.controller;

import com.example.smartshop.entity.Product;
import com.example.smartshop.mapper.ProductMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductMapper productMapper;

    @GetMapping("/products")
    public String listProducts(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "3") int pageSize,
            @RequestParam(required = false) String keyword,
            Model model) {

        PageHelper.startPage(pageNum, pageSize);
        List<Product> products = productMapper.findAllProducts(keyword);
        PageInfo<Product> pageInfo = new PageInfo<>(products);

        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("keyword", keyword);

        return "productList";
    }

    // 新增：删除商品
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        productMapper.deleteById(id);
        return "redirect:/products";
    }
}