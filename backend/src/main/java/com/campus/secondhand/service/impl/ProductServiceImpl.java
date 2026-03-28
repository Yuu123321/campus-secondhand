package com.campus.secondhand.service.impl;

import com.campus.secondhand.dto.ProductDTO;
import com.campus.secondhand.entity.Product;
import com.campus.secondhand.mapper.ProductMapper;
import com.campus.secondhand.service.ProductService;
import com.campus.secondhand.service.ProductImageService;
import com.campus.secondhand.entity.ProductImage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private ProductImageService productImageService;

    @Override
    @Transactional
    public Product publishProduct(Product product) {
        product.setStatus(1); // 1-在售
        product.setViewCount(0);
        productMapper.insert(product);
        return product;
    }

    @Override
    public List<ProductDTO> getProductList(int page, int size) {
        int offset = (page - 1) * size;
        List<Product> products = productMapper.selectList(offset, size);
        return products.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product = productMapper.selectByPrimaryKey(id);
        if (product == null) {
            return null;
        }
        // 增加浏览次数
        product.setViewCount(product.getViewCount() + 1);
        productMapper.updateByPrimaryKeySelective(product);
        return convertToDTO(product);
    }

    @Override
    @Transactional
    public Product updateProduct(Product product) {
        productMapper.updateByPrimaryKeySelective(product);
        return product;
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        productMapper.deleteByPrimaryKey(id);
        productImageService.deleteProductImages(id);
    }

    @Override
    public List<ProductDTO> getProductsByUserId(Long userId, int page, int size) {
        int offset = (page - 1) * size;
        List<Product> products = productMapper.selectByUserId(userId, offset, size);
        return products.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private ProductDTO convertToDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setUserId(product.getUserId());
        dto.setCategoryId(product.getCategoryId());
        dto.setTitle(product.getTitle());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setStatus(product.getStatus());
        dto.setViewCount(product.getViewCount());
        
        // 获取商品图片
        List<ProductImage> images = productImageService.getProductImages(product.getId());
        List<String> imageUrls = images.stream().map(ProductImage::getUrl).collect(Collectors.toList());
        dto.setImages(imageUrls);
        
        return dto;
    }
}