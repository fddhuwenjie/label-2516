package com.petadopt.controller;

import com.petadopt.entity.OperationLog;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/log", produces = "application/json;charset=UTF-8")
public class OperationLogController {
    
    @Autowired
    private OperationLogService logService;

    /**
     * 获取操作日志列表（管理员）
     */
    @GetMapping("/list")
    public Result<PageResult<OperationLog>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String module,
            @RequestParam(required = false) String operation) {
        return logService.list(page, size, module, operation);
    }

    /**
     * 获取用户操作日志
     */
    @GetMapping("/user/{userId}")
    public Result<PageResult<OperationLog>> listByUser(
            @PathVariable Integer userId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int size) {
        return logService.listByUser(userId, page, size);
    }
}
