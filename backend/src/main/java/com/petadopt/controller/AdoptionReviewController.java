package com.petadopt.controller;

import com.petadopt.entity.AdoptionReview;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.service.AdoptionReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/review", produces = "application/json;charset=UTF-8")
public class AdoptionReviewController {
    @Autowired
    private AdoptionReviewService adoptionReviewService;

    @PostMapping("/submit")
    public Result<Void> submit(@RequestBody AdoptionReview review) {
        return adoptionReviewService.submitReview(review);
    }

    @GetMapping("/adopt/{adoptId}")
    public Result<AdoptionReview> getByAdoptId(@PathVariable Integer adoptId) {
        return adoptionReviewService.getByAdoptId(adoptId);
    }

    @GetMapping("/stories")
    public Result<List<AdoptionReview>> stories(@RequestParam(defaultValue = "1") int page,
                                                 @RequestParam(defaultValue = "6") int size) {
        return adoptionReviewService.listHighRated(page, size);
    }

    @GetMapping("/user/{userId}")
    public Result<PageResult<AdoptionReview>> listByUser(@PathVariable Integer userId,
                                                          @RequestParam(defaultValue = "1") int page,
                                                          @RequestParam(defaultValue = "10") int size) {
        return adoptionReviewService.listByUserId(userId, page, size);
    }
}
