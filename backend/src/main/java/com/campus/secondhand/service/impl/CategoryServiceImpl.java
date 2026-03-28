package com.campus.secondhand.service.impl;

import com.campus.secondhand.dto.CategoryDTO;
import com.campus.secondhand.entity.Category;
import com.campus.secondhand.mapper.CategoryMapper;
import com.campus.secondhand.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<CategoryDTO> getCategoryList() {
        List<Category> categories = categoryMapper.selectAll();
        return buildCategoryTree(categories);
    }

    @Override
    public CategoryDTO getCategoryById(Long id) {
        Category category = categoryMapper.selectByPrimaryKey(id);
        if (category == null) {
            return null;
        }
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setParentId(category.getParentId());
        dto.setLevel(category.getLevel());
        dto.setSort(category.getSort());
        return dto;
    }

    @Override
    public List<CategoryDTO> getChildCategories(Long parentId) {
        List<Category> categories = categoryMapper.selectByParentId(parentId);
        return categories.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private List<CategoryDTO> buildCategoryTree(List<Category> categories) {
        // 先转换所有分类为DTO
        List<CategoryDTO> dtos = categories.stream().map(this::convertToDTO).collect(Collectors.toList());
        
        // 构建分类树
        return dtos.stream()
                .filter(dto -> dto.getParentId() == null)
                .peek(parent -> parent.setChildren(
                        dtos.stream()
                                .filter(child -> parent.getId().equals(child.getParentId()))
                                .collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
    }

    private CategoryDTO convertToDTO(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setParentId(category.getParentId());
        dto.setLevel(category.getLevel());
        dto.setSort(category.getSort());
        return dto;
    }
}