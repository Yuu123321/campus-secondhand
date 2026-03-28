package com.campus.secondhand.mapper;

import com.campus.secondhand.entity.Product;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductMapper {
    void insert(Product product);
    Product selectByPrimaryKey(Long id);
    List<Product> selectList(int offset, int size);
    List<Product> selectByUserId(Long userId, int offset, int size);
    void updateByPrimaryKeySelective(Product product);
    void deleteByPrimaryKey(Long id);
}