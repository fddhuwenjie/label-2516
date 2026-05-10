package com.petadopt.controller;

import com.petadopt.entity.AdoptionReview;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.service.AdoptionReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(value = "/adoption-review", produces = "application/json;charset=UTF-8")
public class AdoptionReviewController {
    @Autowired
    private AdoptionReviewService adoptionReviewService;

    @GetMapping("/adopt/{adoptId}")
    public Result<AdoptionReview> getByAdoptId(@PathVariable Integer adoptId) {
        return adoptionReviewService.getByAdoptId(adoptId);
    }

    @GetMapping("/good-reviews")
    public Result<PageResult<AdoptionReview>> listGoodReviews(@RequestParam(defaultValue = "1") int page,
                                                               @RequestParam(defaultValue = "10") int size) {
        return adoptionReviewService.listGoodReviews(page, size);
    }

    @GetMapping("/user/{userId}")
    public Result<PageResult<AdoptionReview>> listByUser(@PathVariable Integer userId,
                                                         @RequestParam(defaultValue = "1") int page,
                                                         @RequestParam(defaultValue = "10") int size) {
        return adoptionReviewService.listByUser(userId, page, size);
    }

    @PostMapping("/create")
    public Result<Void> create(@RequestBody Map<String, Object> params) {
        Integer adoptId = (Integer) params.get("adoptId");
        Integer userId = (Integer) params.get("userId");
        Integer score = (Integer) params.get("score");
        String content = (String) params.get("content");
        return adoptionReviewService.createReview(adoptId, userId, score, content);
    }
}
