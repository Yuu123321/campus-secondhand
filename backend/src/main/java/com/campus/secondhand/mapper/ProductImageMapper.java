package com.campus.secondhand.mapper;

import com.campus.secondhand.entity.ProductImage;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductImageMapper {
    void insert(ProductImage productImage);
    List<ProductImage> selectByProductId(Long productId);
    void deleteByProductId(Long productId);
}