package com.petadopt.mapper;

import com.petadopt.entity.VisitRecord;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface VisitRecordMapper {
    VisitRecord findById(@Param("id") Integer id);
    VisitRecord findByVisitTaskId(@Param("visitTaskId") Integer visitTaskId);
    VisitRecord findByAdoptId(@Param("adoptId") Integer adoptId);
    int insert(VisitRecord visitRecord);
    List<VisitRecord> findByPetId(@Param("petId") Integer petId);
}
