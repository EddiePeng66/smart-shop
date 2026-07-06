package com.example.smartshop.controller;

import com.example.smartshop.entity.Category;
import com.example.smartshop.entity.Product;
import com.example.smartshop.mapper.CategoryMapper;
import com.example.smartshop.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
public class ProductAddController {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    // 显示添加商品页面
    @GetMapping("/products/add")
    public String addProductPage(Model model) {
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("categories", categories);
        return "productAdd";
    }

    // 处理添加商品请求
    @PostMapping("/products/add")
    public String addProduct(
            @RequestParam String name,
            @RequestParam Double price,
            @RequestParam Integer catId,
            @RequestParam String descp,
            @RequestParam String releaseDate,
            @RequestParam(required = false) String photoUrl) {

        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setCatId(catId);
        product.setDescp(descp);

        // 处理日期
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(releaseDate);
            product.setReleaseDate(date);
        } catch (Exception e) {
            product.setReleaseDate(new Date());
        }

        // 图片路径（如果没有上传，使用默认占位图）
        if (photoUrl != null && !photoUrl.isEmpty()) {
            product.setPhotoUrl(photoUrl);
        } else {
            product.setPhotoUrl("/images/default.jpg");
        }

        productMapper.insert(product);

        return "redirect:/products";
    }
}