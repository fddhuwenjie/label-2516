package com.petadopt.mapper;

import com.petadopt.entity.User;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface UserMapper {
    User findByUsername(@Param("username") String username);
    User findById(@Param("id") Integer id);
    User findByEmail(@Param("email") String email);
    int insert(User user);
    int update(User user);
    List<User> findAll(@Param("offset") int offset, @Param("size") int size);
    int count();
    int checkPhone(@Param("phone") String phone, @Param("excludeId") Integer excludeId);
    int checkEmail(@Param("email") String email, @Param("excludeId") Integer excludeId);
}
