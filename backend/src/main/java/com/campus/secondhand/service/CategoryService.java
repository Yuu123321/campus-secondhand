package com.campus.secondhand.service;

import com.campus.secondhand.dto.CategoryDTO;
import com.campus.secondhand.entity.Category;
import java.util.List;

public interface CategoryService {
    List<CategoryDTO> getCategoryList();
    CategoryDTO getCategoryById(Long id);
    List<CategoryDTO> getChildCategories(Long parentId);
}