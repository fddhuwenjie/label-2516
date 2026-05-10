package com.petadopt.controller;

import com.petadopt.entity.FollowUp;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.service.FollowUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(value = "/followup", produces = "application/json;charset=UTF-8")
public class FollowUpController {
    @Autowired
    private FollowUpService followUpService;

    @GetMapping("/list")
    public Result<PageResult<FollowUp>> list(@RequestParam(required = false) Integer status,
                                              @RequestParam(defaultValue = "1") int page,
                                              @RequestParam(defaultValue = "10") int size) {
        if (status != null) {
            return followUpService.listByStatus(status, page, size);
        }
        return followUpService.listAll(page, size);
    }

    @GetMapping("/{id}")
    public Result<FollowUp> getById(@PathVariable Integer id) {
        return followUpService.getById(id);
    }

    @GetMapping("/adopt/{adoptId}")
    public Result<FollowUp> getByAdoptId(@PathVariable Integer adoptId) {
        return followUpService.getByAdoptId(adoptId);
    }

    @PutMapping("/fill/{id}")
    public Result<Void> fillFollowUp(@PathVariable Integer id, @RequestBody Map<String, Object> params) {
        String petHealth = (String) params.get("petHealth");
        Integer careScore = (Integer) params.get("careScore");
        String remark = (String) params.get("remark");
        return followUpService.fillFollowUp(id, petHealth, careScore, remark);
    }

    @GetMapping("/user/{userId}")
    public Result<PageResult<FollowUp>> listByUser(@PathVariable Integer userId,
                                                    @RequestParam(defaultValue = "1") int page,
                                                    @RequestParam(defaultValue = "10") int size) {
        return followUpService.listByUserId(userId, page, size);
    }
}
