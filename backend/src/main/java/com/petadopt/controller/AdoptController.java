package com.petadopt.controller;

import com.petadopt.entity.Adopt;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.service.AdoptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(value = "/adopt", produces = "application/json;charset=UTF-8")
public class AdoptController {
    @Autowired
    private AdoptService adoptService;

    @PostMapping("/apply")
    public Result<Void> apply(@RequestBody Adopt adopt) {
        return adoptService.apply(adopt);
    }

    @GetMapping("/user/{userId}")
    public Result<PageResult<Adopt>> listByUser(@PathVariable Integer userId,
                                                @RequestParam(defaultValue = "1") int page,
                                                @RequestParam(defaultValue = "10") int size) {
        return adoptService.listByUser(userId, page, size);
    }

    @GetMapping("/list")
    public Result<PageResult<Adopt>> list(@RequestParam(required = false) Integer status,
                                          @RequestParam(defaultValue = "1") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        if (status != null) {
            return adoptService.listByStatus(status, page, size);
        }
        return adoptService.listAll(page, size);
    }

    @PutMapping("/audit/{id}")
    public Result<Void> audit(@PathVariable Integer id, @RequestBody Map<String, Object> params) {
        Integer status = (Integer) params.get("status");
        String remark = (String) params.get("remark");
        return adoptService.audit(id, status, remark);
    }

    @GetMapping("/{id}")
    public Result<Adopt> getById(@PathVariable Integer id) {
        return adoptService.getById(id);
    }
}
