package com.petadopt.controller;

import com.petadopt.entity.Result;
import com.petadopt.entity.VisitRecord;
import com.petadopt.service.VisitRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(value = "/visit-record", produces = "application/json;charset=UTF-8")
public class VisitRecordController {
    @Autowired
    private VisitRecordService visitRecordService;

    @GetMapping("/task/{visitTaskId}")
    public Result<VisitRecord> getByVisitTaskId(@PathVariable Integer visitTaskId) {
        return visitRecordService.getByVisitTaskId(visitTaskId);
    }

    @GetMapping("/adopt/{adoptId}")
    public Result<VisitRecord> getByAdoptId(@PathVariable Integer adoptId) {
        return visitRecordService.getByAdoptId(adoptId);
    }

    @PostMapping("/create")
    public Result<Void> create(@RequestBody Map<String, Object> params) {
        Integer visitTaskId = (Integer) params.get("visitTaskId");
        String petHealth = (String) params.get("petHealth");
        Integer careScore = (Integer) params.get("careScore");
        String remark = (String) params.get("remark");
        return visitRecordService.createVisitRecord(visitTaskId, petHealth, careScore, remark);
    }
}
