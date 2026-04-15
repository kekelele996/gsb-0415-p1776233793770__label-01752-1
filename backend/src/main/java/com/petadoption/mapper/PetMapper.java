package com.petadoption.mapper;

import com.petadoption.dto.PetQueryDTO;
import com.petadoption.entity.Pet;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface PetMapper {
    List<Pet> findByCondition(PetQueryDTO query);
    long countByCondition(PetQueryDTO query);
    Pet findById(@Param("id") Long id);
    List<String> findAllBreeds();
    int updateStatus(@Param("id") Long id, @Param("status") String status);
}
