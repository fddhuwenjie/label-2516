package com.petadopt.controller;

import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.entity.VisitTask;
import com.petadopt.service.VisitTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/visit-task", produces = "application/json;charset=UTF-8")
public class VisitTaskController {
    @Autowired
    private VisitTaskService visitTaskService;

    @GetMapping("/{id}")
    public Result<VisitTask> getById(@PathVariable Integer id) {
        return visitTaskService.getById(id);
    }

    @GetMapping("/adopt/{adoptId}")
    public Result<VisitTask> getByAdoptId(@PathVariable Integer adoptId) {
        return visitTaskService.getByAdoptId(adoptId);
    }

    @GetMapping("/list")
    public Result<PageResult<VisitTask>> list(@RequestParam(required = false) Integer status,
                                               @RequestParam(defaultValue = "1") int page,
                                               @RequestParam(defaultValue = "10") int size) {
        return visitTaskService.listByStatus(status, page, size);
    }
}
