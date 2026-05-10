package com.petadopt.service;

import com.petadopt.entity.Result;
import com.petadopt.entity.VisitRecord;
import com.petadopt.entity.VisitTask;
import com.petadopt.mapper.VisitRecordMapper;
import com.petadopt.mapper.VisitTaskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisitRecordService {
    @Autowired
    private VisitRecordMapper visitRecordMapper;
    @Autowired
    private VisitTaskMapper visitTaskMapper;

    public Result<VisitRecord> getByVisitTaskId(Integer visitTaskId) {
        return Result.success(visitRecordMapper.findByVisitTaskId(visitTaskId));
    }

    public Result<VisitRecord> getByAdoptId(Integer adoptId) {
        return Result.success(visitRecordMapper.findByAdoptId(adoptId));
    }

    @Transactional
    public Result<Void> createVisitRecord(Integer visitTaskId, String petHealth, Integer careScore, String remark) {
        if (careScore == null || careScore < 1 || careScore > 5) {
            return Result.error("评分必须在1-5分之间");
        }
        VisitTask task = visitTaskMapper.findById(visitTaskId);
        if (task == null) {
            return Result.error("回访任务不存在");
        }
        if (task.getStatus() == 1) {
            return Result.error("该回访任务已完成");
        }
        VisitRecord record = new VisitRecord();
        record.setVisitTaskId(visitTaskId);
        record.setAdoptId(task.getAdoptId());
        record.setPetHealth(petHealth);
        record.setCareScore(careScore);
        record.setRemark(remark);
        visitRecordMapper.insert(record);

        task.setStatus(1);
        visitTaskMapper.update(task);

        return Result.success();
    }
}
