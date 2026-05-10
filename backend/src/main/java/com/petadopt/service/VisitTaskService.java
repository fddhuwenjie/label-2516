package com.petadopt.service;

import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.entity.VisitTask;
import com.petadopt.mapper.VisitTaskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitTaskService {
    @Autowired
    private VisitTaskMapper visitTaskMapper;

    public Result<VisitTask> getById(Integer id) {
        VisitTask task = visitTaskMapper.findById(id);
        if (task == null) return Result.error("回访任务不存在");
        return Result.success(task);
    }

    public Result<VisitTask> getByAdoptId(Integer adoptId) {
        return Result.success(visitTaskMapper.findByAdoptId(adoptId));
    }

    public Result<PageResult<VisitTask>> listByStatus(Integer status, int page, int size) {
        int offset = (page - 1) * size;
        List<VisitTask> list;
        int total;
        if (status != null) {
            list = visitTaskMapper.findByStatus(status, offset, size);
            total = visitTaskMapper.countByStatus(status);
        } else {
            list = visitTaskMapper.findAll(offset, size);
            total = visitTaskMapper.count();
        }
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public int insert(VisitTask visitTask) {
        return visitTaskMapper.insert(visitTask);
    }
}
