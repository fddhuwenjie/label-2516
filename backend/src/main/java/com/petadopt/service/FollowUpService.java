package com.petadopt.service;

import com.petadopt.entity.FollowUp;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.mapper.FollowUpMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class FollowUpService {
    @Autowired
    private FollowUpMapper followUpMapper;

    public void createFollowUp(Integer adoptId, Integer petId, Integer userId) {
        FollowUp followUp = new FollowUp();
        followUp.setAdoptId(adoptId);
        followUp.setPetId(petId);
        followUp.setUserId(userId);
        followUp.setStatus(0);

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        followUp.setExpectedDate(cal.getTime());

        followUpMapper.insert(followUp);
    }

    public Result<PageResult<FollowUp>> listByStatus(Integer status, int page, int size) {
        int offset = (page - 1) * size;
        List<FollowUp> list = followUpMapper.findByStatus(status, offset, size);
        int total = followUpMapper.countByStatus(status);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<FollowUp>> listAll(int page, int size) {
        int offset = (page - 1) * size;
        List<FollowUp> list = followUpMapper.findAll(offset, size);
        int total = followUpMapper.count();
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<FollowUp> getById(Integer id) {
        return Result.success(followUpMapper.findById(id));
    }

    public Result<FollowUp> getByAdoptId(Integer adoptId) {
        return Result.success(followUpMapper.findByAdoptId(adoptId));
    }

    public Result<Void> fillFollowUp(Integer id, String petHealth, Integer careScore, String remark) {
        FollowUp followUp = followUpMapper.findById(id);
        if (followUp == null) return Result.error("回访记录不存在");
        if (followUp.getStatus() == 1) return Result.error("该回访已完成");
        if (careScore < 1 || careScore > 5) return Result.error("评分需在1-5之间");

        Date today = new Date();
        if (today.before(followUp.getExpectedDate())) {
            return Result.error("尚未到达预计回访日期，无法填写回访记录");
        }

        followUp.setPetHealth(petHealth);
        followUp.setCareScore(careScore);
        followUp.setRemark(remark);
        followUp.setStatus(1);
        followUp.setFollowTime(today);
        followUpMapper.update(followUp);
        return Result.success();
    }

    public Result<PageResult<FollowUp>> listByUserId(Integer userId, int page, int size) {
        int offset = (page - 1) * size;
        List<FollowUp> list = followUpMapper.findByUserId(userId, offset, size);
        int total = followUpMapper.countByUserId(userId);
        return Result.success(new PageResult<>(list, total, page, size));
    }
}
