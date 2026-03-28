package com.campus.secondhand.controller;

import com.campus.secondhand.dto.ProductDTO;
import com.campus.secondhand.entity.Product;
import com.campus.secondhand.service.ProductService;
import com.campus.secondhand.service.ProductImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductImageService productImageService;

    @PostMapping("/publish")
    public ResponseEntity<?> publishProduct(@RequestBody Map<String, Object> productData) {
        // 解析商品数据
        Product product = new Product();
        product.setUserId((Long) productData.get("userId"));
        product.setCategoryId((Long) productData.get("categoryId"));
        product.setTitle((String) productData.get("title"));
        product.setDescription((String) productData.get("description"));
        product.setPrice((java.math.BigDecimal) productData.get("price"));
        
        // 发布商品
        Product publishedProduct = productService.publishProduct(product);
        
        // 保存商品图片
        List<String> imageUrls = (List<String>) productData.get("images");
        if (imageUrls != null && !imageUrls.isEmpty()) {
            productImageService.saveProductImages(publishedProduct.getId(), imageUrls);
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).body(publishedProduct);
    }

    @GetMapping("/list")
    public ResponseEntity<?> getProductList(@RequestParam int page, @RequestParam int size) {
        List<ProductDTO> products = productService.getProductList(page, size);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/detail")
    public ResponseEntity<?> getProductDetail(@RequestParam Long id) {
        ProductDTO product = productService.getProductById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateProduct(@RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(product);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteProduct(@RequestParam Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/user")
    public ResponseEntity<?> getProductsByUserId(@RequestParam Long userId, @RequestParam int page, @RequestParam int size) {
        List<ProductDTO> products = productService.getProductsByUserId(userId, page, size);
        return ResponseEntity.ok(products);
    }
}