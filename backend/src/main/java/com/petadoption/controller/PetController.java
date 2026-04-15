package com.petadoption.controller;

import com.petadoption.common.PageResult;
import com.petadoption.common.Result;
import com.petadoption.dto.PetQueryDTO;
import com.petadoption.entity.Pet;
import com.petadoption.service.PetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    @Autowired
    private PetService petService;

    @GetMapping("/list")
    public Result<PageResult<Pet>> list(@Valid PetQueryDTO query) {
        PageResult<Pet> result = petService.queryPets(query);
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<Pet> detail(@PathVariable Long id) {
        Pet pet = petService.getDetail(id);
        return Result.success(pet);
    }

    @GetMapping("/breeds")
    public Result<List<String>> breeds() {
        return Result.success(petService.getAllBreeds());
    }
}
