package com.petadopt.mapper;

import com.petadopt.entity.UserPreference;
import org.apache.ibatis.annotations.Param;

public interface UserPreferenceMapper {
    UserPreference findByUserId(@Param("userId") Integer userId);
    int insert(UserPreference preference);
    int update(UserPreference preference);
}
