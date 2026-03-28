package com.campus.secondhand.service;

import com.campus.secondhand.dto.ProductDTO;
import com.campus.secondhand.entity.Product;
import java.util.List;

public interface ProductService {
    Product publishProduct(Product product);
    List<ProductDTO> getProductList(int page, int size);
    ProductDTO getProductById(Long id);
    Product updateProduct(Product product);
    void deleteProduct(Long id);
    List<ProductDTO> getProductsByUserId(Long userId, int page, int size);
}