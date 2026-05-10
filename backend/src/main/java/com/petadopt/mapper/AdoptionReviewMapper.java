package com.petadopt.mapper;

import com.petadopt.entity.AdoptionReview;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AdoptionReviewMapper {
    int insert(AdoptionReview review);
    AdoptionReview findByAdoptId(@Param("adoptId") Integer adoptId);
    AdoptionReview findById(@Param("id") Integer id);
    List<AdoptionReview> findHighRated(@Param("minScore") Integer minScore, @Param("offset") int offset, @Param("size") int size);
    int countByPetId(@Param("petId") Integer petId);
    int countGoodByPetId(@Param("petId") Integer petId, @Param("minScore") Integer minScore);
    List<AdoptionReview> findByUserId(@Param("userId") Integer userId, @Param("offset") int offset, @Param("size") int size);
    int countByUserId(@Param("userId") Integer userId);
}
