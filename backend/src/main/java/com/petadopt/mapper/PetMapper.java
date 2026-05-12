package com.petadopt.mapper;

import com.petadopt.entity.Pet;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface PetMapper {
    Pet findById(@Param("id") Integer id);
    int insert(Pet pet);
    int update(Pet pet);
    int delete(@Param("id") Integer id);
    List<Pet> findByCondition(@Param("breed") String breed, @Param("adoptStatus") Integer adoptStatus, 
                              @Param("offset") int offset, @Param("size") int size);
    int countByCondition(@Param("breed") String breed, @Param("adoptStatus") Integer adoptStatus);
    List<Pet> findAll();
    int updateReviewStats(@Param("petId") Integer petId);
}
