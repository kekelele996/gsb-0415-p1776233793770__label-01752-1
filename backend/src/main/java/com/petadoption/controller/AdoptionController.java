package com.petadoption.controller;

import com.petadoption.common.BusinessException;
import com.petadoption.common.Result;
import com.petadoption.dto.AdoptionApplyDTO;
import com.petadoption.entity.AdoptionApplication;
import com.petadoption.service.AdoptionService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adoption")
public class AdoptionController {

    @Autowired
    private AdoptionService adoptionService;

    @PostMapping("/apply")
    public Result<AdoptionApplication> apply(@Valid @RequestBody AdoptionApplyDTO dto, HttpSession session) {
        Long userId = getUserId(session);
        AdoptionApplication app = adoptionService.apply(userId, dto);
        return Result.success(app);
    }

    @GetMapping("/my")
    public Result<List<AdoptionApplication>> myApplications(HttpSession session) {
        Long userId = getUserId(session);
        return Result.success(adoptionService.getMyApplications(userId));
    }

    @GetMapping("/detail/{id}")
    public Result<AdoptionApplication> detail(@PathVariable Long id) {
        return Result.success(adoptionService.getDetail(id));
    }

    @DeleteMapping("/cancel/{id}")
    public Result<Void> cancel(@PathVariable Long id, HttpSession session) {
        Long userId = getUserId(session);
        adoptionService.cancel(userId, id);
        return Result.success();
    }

    private Long getUserId(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            throw new BusinessException(401, "请先登录");
        }
        return userId;
    }
}
