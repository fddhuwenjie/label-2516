package com.petadopt.mapper;

import com.petadopt.entity.Adopt;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface AdoptMapper {
    Adopt findById(@Param("id") Integer id);
    int insert(Adopt adopt);
    int update(Adopt adopt);
    List<Adopt> findByUserId(@Param("userId") Integer userId, @Param("offset") int offset, @Param("size") int size);
    int countByUserId(@Param("userId") Integer userId);
    List<Adopt> findByStatus(@Param("status") Integer status, @Param("offset") int offset, @Param("size") int size);
    int countByStatus(@Param("status") Integer status);
    List<Adopt> findAll(@Param("offset") int offset, @Param("size") int size);
    int count();
    int checkExist(@Param("userId") Integer userId, @Param("petId") Integer petId);
    int countByPetId(@Param("petId") Integer petId);
}
