package com.petadopt.service;

import com.petadopt.entity.Adopt;
import com.petadopt.entity.AdoptionReview;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Pet;
import com.petadopt.entity.Result;
import com.petadopt.mapper.AdoptMapper;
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
    private AdoptMapper adoptMapper;
    @Autowired
    private PetMapper petMapper;

    public Result<AdoptionReview> getByAdoptId(Integer adoptId) {
        return Result.success(adoptionReviewMapper.findByAdoptId(adoptId));
    }

    public Result<PageResult<AdoptionReview>> listGoodReviews(int page, int size) {
        int offset = (page - 1) * size;
        List<AdoptionReview> list = adoptionReviewMapper.findGoodReviews(offset, size);
        int total = adoptionReviewMapper.countGoodReviews();
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<AdoptionReview>> listByUser(Integer userId, int page, int size) {
        int offset = (page - 1) * size;
        List<AdoptionReview> list = adoptionReviewMapper.findByUserId(userId, offset, size);
        int total = adoptionReviewMapper.countByUserId(userId);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    @Transactional
    public Result<Void> createReview(Integer adoptId, Integer userId, Integer score, String content) {
        if (score == null || score < 1 || score > 5) {
            return Result.error("评分必须在1-5分之间");
        }
        Adopt adopt = adoptMapper.findById(adoptId);
        if (adopt == null) {
            return Result.error("领养申请不存在");
        }
        if (adopt.getStatus() != 1) {
            return Result.error("只有审核通过的领养申请才能评价");
        }
        if (!adopt.getUserId().equals(userId)) {
            return Result.error("只能评价自己的领养申请");
        }
        if (adoptionReviewMapper.findByAdoptId(adoptId) != null) {
            return Result.error("该领养申请已评价过");
        }
        AdoptionReview review = new AdoptionReview();
        review.setAdoptId(adoptId);
        review.setUserId(userId);
        review.setPetId(adopt.getPetId());
        review.setScore(score);
        review.setContent(content);
        adoptionReviewMapper.insert(review);

        Pet pet = petMapper.findById(adopt.getPetId());
        if (pet != null) {
            int reviewCount = pet.getReviewCount() == null ? 0 : pet.getReviewCount();
            int goodReviewCount = pet.getGoodReviewCount() == null ? 0 : pet.getGoodReviewCount();
            reviewCount++;
            if (score >= 4) {
                goodReviewCount++;
            }
            pet.setReviewCount(reviewCount);
            pet.setGoodReviewCount(goodReviewCount);
            if (reviewCount > 0) {
                double rate = (double) goodReviewCount / reviewCount * 100;
                BigDecimal bd = new BigDecimal(rate).setScale(2, RoundingMode.HALF_UP);
                pet.setGoodReviewRate(bd.doubleValue());
            } else {
                pet.setGoodReviewRate(0.00);
            }
            petMapper.update(pet);
        }

        return Result.success();
    }
}
