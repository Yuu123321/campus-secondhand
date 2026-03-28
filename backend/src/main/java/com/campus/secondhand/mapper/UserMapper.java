package com.campus.secondhand.mapper;

import com.campus.secondhand.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    void insert(User user);
    User selectByPrimaryKey(Long id);
    User selectByUsername(String username);
    void updateByPrimaryKeySelective(User user);
    int countByUsername(String username);
    int countByEmail(String email);
    int countByPhone(String phone);
}