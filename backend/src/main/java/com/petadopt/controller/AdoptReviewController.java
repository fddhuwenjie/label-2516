package com.petadopt.controller;

import com.petadopt.entity.AdoptReview;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.service.AdoptReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/review", produces = "application/json;charset=UTF-8")
public class AdoptReviewController {
    @Autowired
    private AdoptReviewService adoptReviewService;

    @GetMapping("/{id}")
    public Result<AdoptReview> getById(@PathVariable Integer id) {
        return adoptReviewService.getById(id);
    }

    @GetMapping("/adopt/{adoptId}")
    public Result<AdoptReview> getByAdoptId(@PathVariable Integer adoptId) {
        return adoptReviewService.getByAdoptId(adoptId);
    }

    @PostMapping("/submit")
    public Result<Void> submitReview(@RequestBody AdoptReview review) {
        return adoptReviewService.submitReview(review);
    }

    @GetMapping("/user/{userId}")
    public Result<PageResult<AdoptReview>> listByUserId(@PathVariable Integer userId,
                                                        @RequestParam(defaultValue = "1") int page,
                                                        @RequestParam(defaultValue = "10") int size) {
        return adoptReviewService.listByUserId(userId, page, size);
    }

    @GetMapping("/pet/{petId}")
    public Result<PageResult<AdoptReview>> listByPetId(@PathVariable Integer petId,
                                                       @RequestParam(defaultValue = "1") int page,
                                                       @RequestParam(defaultValue = "10") int size) {
        return adoptReviewService.listByPetId(petId, page, size);
    }

    @GetMapping("/good")
    public Result<PageResult<AdoptReview>> listGoodReviews(@RequestParam(defaultValue = "1") int page,
                                                           @RequestParam(defaultValue = "10") int size) {
        return adoptReviewService.listGoodReviews(page, size);
    }
}
