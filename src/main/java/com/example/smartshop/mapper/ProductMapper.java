package com.example.smartshop.mapper;

import com.example.smartshop.entity.Product;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("<script>" +
            "SELECT p.*, c.name AS category_name " +
            "FROM product p " +
            "LEFT JOIN category c ON p.cat_id = c.id " +
            "<where> " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "p.name LIKE CONCAT('%', #{keyword}, '%') " +
            "</if>" +
            "</where>" +
            "</script>")
    List<Product> findAllProducts(@Param("keyword") String keyword);

    @Insert("INSERT INTO product (name, photo_url, price, descp, release_date, cat_id) " +
            "VALUES (#{name}, #{photoUrl}, #{price}, #{descp}, #{releaseDate}, #{catId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);

    @Delete("DELETE FROM product WHERE id = #{id}")
    int deleteById(Integer id);

    // 新增：统计商品总数
    @Select("SELECT COUNT(*) FROM product")
    int countAll();
}