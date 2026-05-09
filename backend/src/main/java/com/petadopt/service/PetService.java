package com.petadopt.service;

import com.petadopt.entity.PageResult;
import com.petadopt.entity.Pet;
import com.petadopt.entity.Result;
import com.petadopt.mapper.AdoptMapper;
import com.petadopt.mapper.PetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {
    @Autowired
    private PetMapper petMapper;
    
    @Autowired
    private AdoptMapper adoptMapper;

    public Result<PageResult<Pet>> list(String breed, Integer adoptStatus, int page, int size) {
        int offset = (page - 1) * size;
        List<Pet> list = petMapper.findByCondition(breed, adoptStatus, offset, size);
        int total = petMapper.countByCondition(breed, adoptStatus);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<Pet> getById(Integer id) {
        return Result.success(petMapper.findById(id));
    }

    public Result<Void> add(Pet pet) {
        pet.setAdoptStatus(0);
        petMapper.insert(pet);
        return Result.success();
    }

    public Result<Void> update(Pet pet) {
        petMapper.update(pet);
        return Result.success();
    }

    public Result<Void> delete(Integer id) {
        // 检查是否有关联的领养记录
        if (adoptMapper.countByPetId(id) > 0) {
            return Result.error("该宠物有关联的领养记录，无法删除");
        }
        petMapper.delete(id);
        return Result.success();
    }

    public Result<Void> updateStatus(Integer id, Integer status) {
        Pet pet = petMapper.findById(id);
        if (pet == null) return Result.error("宠物不存在");
        pet.setAdoptStatus(status);
        petMapper.update(pet);
        return Result.success();
    }

    public Result<List<Pet>> all() {
        return Result.success(petMapper.findAll());
    }
}
