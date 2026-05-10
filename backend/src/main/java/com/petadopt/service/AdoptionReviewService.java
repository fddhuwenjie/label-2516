package com.petadopt.service;

import com.petadopt.entity.AdoptionReview;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Pet;
import com.petadopt.entity.Result;
import com.petadopt.mapper.AdoptionReviewMapper;
import com.petadopt.mapper.PetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class AdoptionReviewService {
    @Autowired
    private AdoptionReviewMapper adoptionReviewMapper;
    @Autowired
    private PetMapper petMapper;

    @Transactional
    public Result<Void> submitReview(AdoptionReview review) {
        if (review.getScore() < 1 || review.getScore() > 5) {
            return Result.error("评分需在1-5之间");
        }

        AdoptionReview existing = adoptionReviewMapper.findByAdoptId(review.getAdoptId());
        if (existing != null) {
            return Result.error("该领养已评价，不可重复评价");
        }

        adoptionReviewMapper.insert(review);

        int totalCount = adoptionReviewMapper.countByPetId(review.getPetId());
        int goodCount = adoptionReviewMapper.countGoodByPetId(review.getPetId(), 4);

        BigDecimal rate = new BigDecimal(goodCount)
                .divide(new BigDecimal(totalCount), 2, RoundingMode.HALF_UP)
                .multiply(new BigDecimal(100));

        Pet pet = petMapper.findById(review.getPetId());
        if (pet != null) {
            pet.setGoodRatingRate(rate);
            petMapper.update(pet);
        }

        return Result.success();
    }

    public Result<AdoptionReview> getByAdoptId(Integer adoptId) {
        return Result.success(adoptionReviewMapper.findByAdoptId(adoptId));
    }

    public Result<List<AdoptionReview>> listHighRated(int page, int size) {
        int offset = (page - 1) * size;
        List<AdoptionReview> list = adoptionReviewMapper.findHighRated(4, offset, size);
        return Result.success(list);
    }

    public Result<PageResult<AdoptionReview>> listByUserId(Integer userId, int page, int size) {
        int offset = (page - 1) * size;
        List<AdoptionReview> list = adoptionReviewMapper.findByUserId(userId, offset, size);
        int total = adoptionReviewMapper.countByUserId(userId);
        return Result.success(new PageResult<>(list, total, page, size));
    }
}
