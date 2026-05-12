package com.petadopt.service;

import com.petadopt.entity.AdoptReview;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.mapper.AdoptReviewMapper;
import com.petadopt.mapper.AdoptMapper;
import com.petadopt.mapper.PetMapper;
import com.petadopt.entity.Adopt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdoptReviewService {
    @Autowired
    private AdoptReviewMapper adoptReviewMapper;
    @Autowired
    private AdoptMapper adoptMapper;
    @Autowired
    private PetMapper petMapper;

    public Result<AdoptReview> getById(Integer id) {
        AdoptReview review = adoptReviewMapper.findById(id);
        if (review == null) {
            return Result.error("评价不存在");
        }
        return Result.success(review);
    }

    public Result<AdoptReview> getByAdoptId(Integer adoptId) {
        return Result.success(adoptReviewMapper.findByAdoptId(adoptId));
    }

    @Transactional
    public Result<Void> submitReview(AdoptReview review) {
        if (review.getScore() == null || review.getScore() < 1 || review.getScore() > 5) {
            return Result.error("评分必须在1-5分之间");
        }
        Adopt adopt = adoptMapper.findById(review.getAdoptId());
        if (adopt == null) {
            return Result.error("领养记录不存在");
        }
        if (adopt.getStatus() != 1) {
            return Result.error("只有审核通过的领养才能评价");
        }
        if (!adopt.getUserId().equals(review.getUserId())) {
            return Result.error("只能评价自己的领养记录");
        }
        AdoptReview exist = adoptReviewMapper.findByAdoptId(review.getAdoptId());
        if (exist != null) {
            return Result.error("该领养记录已评价");
        }
        review.setPetId(adopt.getPetId());
        adoptReviewMapper.insert(review);
        petMapper.updateReviewStats(adopt.getPetId());
        return Result.success();
    }

    public Result<PageResult<AdoptReview>> listByUserId(Integer userId, int page, int size) {
        int offset = (page - 1) * size;
        List<AdoptReview> list = adoptReviewMapper.findByUserId(userId, offset, size);
        int total = adoptReviewMapper.countByUserId(userId);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<AdoptReview>> listByPetId(Integer petId, int page, int size) {
        int offset = (page - 1) * size;
        List<AdoptReview> list = adoptReviewMapper.findByPetId(petId, offset, size);
        int total = adoptReviewMapper.countByPetId(petId);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<AdoptReview>> listGoodReviews(int page, int size) {
        int offset = (page - 1) * size;
        List<AdoptReview> list = adoptReviewMapper.findGoodReviews(offset, size);
        int total = adoptReviewMapper.countGoodReviews();
        return Result.success(new PageResult<>(list, total, page, size));
    }
}
