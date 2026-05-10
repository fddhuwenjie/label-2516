package com.petadopt.mapper;

import com.petadopt.entity.AdoptionReview;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface AdoptionReviewMapper {
    AdoptionReview findById(@Param("id") Integer id);
    AdoptionReview findByAdoptId(@Param("adoptId") Integer adoptId);
    int insert(AdoptionReview review);
    List<AdoptionReview> findGoodReviews(@Param("offset") int offset, @Param("size") int size);
    int countGoodReviews();
    List<AdoptionReview> findByUserId(@Param("userId") Integer userId, @Param("offset") int offset, @Param("size") int size);
    int countByUserId(@Param("userId") Integer userId);
}
