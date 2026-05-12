package com.petadopt.service;

import com.petadopt.entity.Adopt;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Pet;
import com.petadopt.entity.Result;
import com.petadopt.entity.VisitTask;
import com.petadopt.mapper.AdoptMapper;
import com.petadopt.mapper.PetMapper;
import com.petadopt.mapper.VisitTaskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class AdoptService {
    @Autowired
    private AdoptMapper adoptMapper;
    @Autowired
    private PetMapper petMapper;
    @Autowired
    private VisitTaskMapper visitTaskMapper;

    public Result<Void> apply(Adopt adopt) {
        Pet pet = petMapper.findById(adopt.getPetId());
        if (pet == null) return Result.error("宠物不存在");
        if (pet.getAdoptStatus() == 1) return Result.error("该宠物已被领养");
        if (adoptMapper.checkExist(adopt.getUserId(), adopt.getPetId()) > 0) {
            return Result.error("您已申请过该宠物");
        }
        adoptMapper.insert(adopt);
        return Result.success();
    }

    public Result<PageResult<Adopt>> listByUser(Integer userId, int page, int size) {
        int offset = (page - 1) * size;
        List<Adopt> list = adoptMapper.findByUserId(userId, offset, size);
        int total = adoptMapper.countByUserId(userId);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<Adopt>> listByStatus(Integer status, int page, int size) {
        int offset = (page - 1) * size;
        List<Adopt> list = adoptMapper.findByStatus(status, offset, size);
        int total = adoptMapper.countByStatus(status);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<Adopt>> listAll(int page, int size) {
        int offset = (page - 1) * size;
        List<Adopt> list = adoptMapper.findAll(offset, size);
        int total = adoptMapper.count();
        return Result.success(new PageResult<>(list, total, page, size));
    }

    @Transactional
    public Result<Void> audit(Integer id, Integer status, String remark) {
        Adopt adopt = adoptMapper.findById(id);
        if (adopt == null) return Result.error("申请记录不存在");
        adopt.setStatus(status);
        adopt.setRemark(remark);
        adoptMapper.update(adopt);
        if (status == 1) {
            Pet pet = petMapper.findById(adopt.getPetId());
            pet.setAdoptStatus(1);
            petMapper.update(pet);
            VisitTask visitTask = new VisitTask();
            visitTask.setAdoptId(adopt.getId());
            visitTask.setUserId(adopt.getUserId());
            visitTask.setPetId(adopt.getPetId());
            visitTask.setStatus(0);
            Calendar cal = Calendar.getInstance();
            cal.setTime(new Date());
            cal.add(Calendar.DAY_OF_MONTH, 7);
            visitTask.setExpectedVisitDate(cal.getTime());
            visitTaskMapper.insert(visitTask);
        }
        return Result.success();
    }

    public Result<Adopt> getById(Integer id) {
        return Result.success(adoptMapper.findById(id));
    }
}
