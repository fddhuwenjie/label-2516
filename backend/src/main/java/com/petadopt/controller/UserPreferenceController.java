package com.petadopt.controller;

import com.petadopt.entity.RecommendedPet;
import com.petadopt.entity.Result;
import com.petadopt.entity.UserPreference;
import com.petadopt.service.UserPreferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping(value = "/preference", produces = "application/json;charset=UTF-8")
public class UserPreferenceController {
    @Autowired
    private UserPreferenceService userPreferenceService;

    @GetMapping("/my")
    public Result<UserPreference> getMyPreference(HttpSession session) {
        Object userIdObj = session.getAttribute("userId");
        if (userIdObj == null) {
            return Result.error("请先登录");
        }
        Integer userId = (Integer) userIdObj;
        return userPreferenceService.getByUserId(userId);
    }

    @PostMapping("/save")
    public Result<Void> savePreference(@RequestBody UserPreference preference, HttpSession session) {
        Object userIdObj = session.getAttribute("userId");
        if (userIdObj == null) {
            return Result.error("请先登录");
        }
        Integer userId = (Integer) userIdObj;
        preference.setUserId(userId);
        return userPreferenceService.save(preference);
    }

    @GetMapping("/recommend")
    public Result<List<RecommendedPet>> getRecommendations(HttpSession session) {
        Object userIdObj = session.getAttribute("userId");
        if (userIdObj == null) {
            return Result.error("请先登录");
        }
        Integer userId = (Integer) userIdObj;
        return userPreferenceService.getRecommendations(userId);
    }
}
