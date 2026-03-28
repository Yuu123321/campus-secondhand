package com.campus.secondhand.mapper;

import com.campus.secondhand.entity.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {
    List<Category> selectAll();
    Category selectByPrimaryKey(Long id);
    List<Category> selectByParentId(Long parentId);
}