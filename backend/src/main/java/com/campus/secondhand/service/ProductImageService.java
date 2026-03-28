package com.campus.secondhand.service;

import com.campus.secondhand.entity.ProductImage;
import java.util.List;

public interface ProductImageService {
    void saveProductImages(Long productId, List<String> imageUrls);
    List<ProductImage> getProductImages(Long productId);
    void deleteProductImages(Long productId);
}