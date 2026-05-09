package com.petadopt.mapper;

import com.petadopt.entity.OperationLog;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface OperationLogMapper {
    int insert(OperationLog log);
    List<OperationLog> findAll(@Param("offset") int offset, @Param("size") int size, 
                               @Param("module") String module, @Param("operation") String operation);
    int count(@Param("module") String module, @Param("operation") String operation);
    List<OperationLog> findByUserId(@Param("userId") Integer userId, @Param("offset") int offset, @Param("size") int size);
    int countByUserId(@Param("userId") Integer userId);
}
