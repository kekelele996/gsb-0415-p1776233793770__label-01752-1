package com.petadoption.mapper;

import com.petadoption.entity.AdoptionApplication;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AdoptionMapper {
    int insert(AdoptionApplication application);
    List<AdoptionApplication> findByUserId(@Param("userId") Long userId);
    AdoptionApplication findById(@Param("id") Long id);
    int updateStatus(@Param("id") Long id, @Param("status") String status);
    AdoptionApplication findByUserIdAndPetId(@Param("userId") Long userId, @Param("petId") Long petId);
}
