package com.example.smartshop.mapper;

import com.example.smartshop.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface CategoryMapper {

    @Select("SELECT * FROM category")
    List<Category> findAll();

    // 新增：统计分类总数
    @Select("SELECT COUNT(*) FROM category")
    int countAll();
}