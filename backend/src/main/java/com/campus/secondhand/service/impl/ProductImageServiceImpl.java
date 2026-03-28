package com.campus.secondhand.service.impl;

import com.campus.secondhand.entity.ProductImage;
import com.campus.secondhand.mapper.ProductImageMapper;
import com.campus.secondhand.service.ProductImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class ProductImageServiceImpl implements ProductImageService {

    @Autowired
    private ProductImageMapper productImageMapper;

    @Override
    @Transactional
    public void saveProductImages(Long productId, List<String> imageUrls) {
        List<ProductImage> images = IntStream.range(0, imageUrls.size())
                .mapToObj(i -> {
                    ProductImage image = new ProductImage();
                    image.setProductId(productId);
                    image.setUrl(imageUrls.get(i));
                    image.setSort(i);
                    image.setCreatedAt(LocalDateTime.now());
                    return image;
                })
                .collect(Collectors.toList());
        
        for (ProductImage image : images) {
            productImageMapper.insert(image);
        }
    }

    @Override
    public List<ProductImage> getProductImages(Long productId) {
        return productImageMapper.selectByProductId(productId);
    }

    @Override
    @Transactional
    public void deleteProductImages(Long productId) {
        productImageMapper.deleteByProductId(productId);
    }
}