package com.petadopt.mapper;

import com.petadopt.entity.VisitTask;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface VisitTaskMapper {
    VisitTask findById(@Param("id") Integer id);
    VisitTask findByAdoptId(@Param("adoptId") Integer adoptId);
    int insert(VisitTask visitTask);
    int update(VisitTask visitTask);
    List<VisitTask> findByStatus(@Param("status") Integer status, @Param("offset") int offset, @Param("size") int size);
    int countByStatus(@Param("status") Integer status);
    List<VisitTask> findByUserId(@Param("userId") Integer userId, @Param("offset") int offset, @Param("size") int size);
    int countByUserId(@Param("userId") Integer userId);
    List<VisitTask> findAll(@Param("offset") int offset, @Param("size") int size);
    int count();
}
