package com.petadopt.mapper;

import com.petadopt.entity.FollowUp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FollowUpMapper {
    int insert(FollowUp followUp);
    FollowUp findById(@Param("id") Integer id);
    FollowUp findByAdoptId(@Param("adoptId") Integer adoptId);
    List<FollowUp> findByStatus(@Param("status") Integer status, @Param("offset") int offset, @Param("size") int size);
    int countByStatus(@Param("status") Integer status);
    List<FollowUp> findAll(@Param("offset") int offset, @Param("size") int size);
    int count();
    int update(FollowUp followUp);
    List<FollowUp> findByUserId(@Param("userId") Integer userId, @Param("offset") int offset, @Param("size") int size);
    int countByUserId(@Param("userId") Integer userId);
}
