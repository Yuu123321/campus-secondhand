package com.campus.secondhand.controller;

import com.campus.secondhand.dto.CategoryDTO;
import com.campus.secondhand.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public ResponseEntity<?> getCategoryList() {
        List<CategoryDTO> categories = categoryService.getCategoryList();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/detail")
    public ResponseEntity<?> getCategoryDetail(@RequestParam Long id) {
        CategoryDTO category = categoryService.getCategoryById(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    @GetMapping("/children")
    public ResponseEntity<?> getChildCategories(@RequestParam Long parentId) {
        List<CategoryDTO> categories = categoryService.getChildCategories(parentId);
        return ResponseEntity.ok(categories);
    }
}