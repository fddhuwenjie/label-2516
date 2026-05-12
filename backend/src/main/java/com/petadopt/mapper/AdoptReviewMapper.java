package com.petadopt.mapper;

import com.petadopt.entity.AdoptReview;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface AdoptReviewMapper {
    AdoptReview findById(@Param("id") Integer id);
    AdoptReview findByAdoptId(@Param("adoptId") Integer adoptId);
    int insert(AdoptReview adoptReview);
    List<AdoptReview> findByUserId(@Param("userId") Integer userId, @Param("offset") int offset, @Param("size") int size);
    int countByUserId(@Param("userId") Integer userId);
    List<AdoptReview> findByPetId(@Param("petId") Integer petId, @Param("offset") int offset, @Param("size") int size);
    int countByPetId(@Param("petId") Integer petId);
    List<AdoptReview> findGoodReviews(@Param("offset") int offset, @Param("size") int size);
    int countGoodReviews();
}
