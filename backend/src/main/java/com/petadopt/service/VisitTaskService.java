package com.petadopt.service;

import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.entity.VisitTask;
import com.petadopt.mapper.VisitTaskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class VisitTaskService {
    @Autowired
    private VisitTaskMapper visitTaskMapper;

    public Result<VisitTask> getById(Integer id) {
        VisitTask task = visitTaskMapper.findById(id);
        if (task == null) {
            return Result.error("回访任务不存在");
        }
        return Result.success(task);
    }

    public Result<VisitTask> getByAdoptId(Integer adoptId) {
        return Result.success(visitTaskMapper.findByAdoptId(adoptId));
    }

    public Result<PageResult<VisitTask>> listByStatus(Integer status, int page, int size) {
        int offset = (page - 1) * size;
        List<VisitTask> list = visitTaskMapper.findByStatus(status, offset, size);
        int total = visitTaskMapper.countByStatus(status);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<VisitTask>> listByUserId(Integer userId, int page, int size) {
        int offset = (page - 1) * size;
        List<VisitTask> list = visitTaskMapper.findByUserId(userId, offset, size);
        int total = visitTaskMapper.countByUserId(userId);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<VisitTask>> listAll(int page, int size) {
        int offset = (page - 1) * size;
        List<VisitTask> list = visitTaskMapper.findAll(offset, size);
        int total = visitTaskMapper.count();
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<Void> completeVisit(Integer id, String petHealth, Integer careScore, String visitRemark) {
        VisitTask task = visitTaskMapper.findById(id);
        if (task == null) {
            return Result.error("回访任务不存在");
        }
        if (task.getStatus() == 1) {
            return Result.error("该回访任务已完成");
        }
        if (careScore == null || careScore < 1 || careScore > 5) {
            return Result.error("评分必须在1-5分之间");
        }
        task.setStatus(1);
        task.setActualVisitDate(new Date());
        task.setPetHealth(petHealth);
        task.setCareScore(careScore);
        task.setVisitRemark(visitRemark);
        visitTaskMapper.update(task);
        return Result.success();
    }
}
