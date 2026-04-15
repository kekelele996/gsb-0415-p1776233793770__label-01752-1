package com.petadoption.service;

import com.petadoption.common.BusinessException;
import com.petadoption.common.PageResult;
import com.petadoption.dto.PetQueryDTO;
import com.petadoption.entity.Pet;
import com.petadoption.mapper.PetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetMapper petMapper;

    public PageResult<Pet> queryPets(PetQueryDTO query) {
        List<Pet> records = petMapper.findByCondition(query);
        long total = petMapper.countByCondition(query);
        return new PageResult<>(records, total, query.getPage(), query.getSize());
    }

    public Pet getDetail(Long id) {
        Pet pet = petMapper.findById(id);
        if (pet == null) {
            throw new BusinessException("宠物信息不存在");
        }
        return pet;
    }

    public List<String> getAllBreeds() {
        return petMapper.findAllBreeds();
    }
}
