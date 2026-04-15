package com.petadoption.service;

import com.petadoption.common.BusinessException;
import com.petadoption.dto.AdoptionApplyDTO;
import com.petadoption.entity.AdoptionApplication;
import com.petadoption.entity.Pet;
import com.petadoption.mapper.AdoptionMapper;
import com.petadoption.mapper.PetMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdoptionService {

    private static final Logger log = LoggerFactory.getLogger(AdoptionService.class);

    @Autowired
    private AdoptionMapper adoptionMapper;

    @Autowired
    private PetMapper petMapper;

    @Transactional
    public AdoptionApplication apply(Long userId, AdoptionApplyDTO dto) {
        Pet pet = petMapper.findById(dto.getPetId());
        if (pet == null) {
            throw new BusinessException("宠物信息不存在");
        }
        if (!"available".equals(pet.getStatus())) {
            throw new BusinessException("该宠物暂不可领养");
        }
        AdoptionApplication existing = adoptionMapper.findByUserIdAndPetId(userId, dto.getPetId());
        if (existing != null) {
            throw new BusinessException("您已提交过该宠物的领养申请");
        }

        AdoptionApplication app = new AdoptionApplication();
        app.setUserId(userId);
        app.setPetId(dto.getPetId());
        app.setReason(dto.getReason());
        app.setExperience(dto.getExperience());
        app.setHousingType(dto.getHousingType());
        app.setStatus("pending");
        adoptionMapper.insert(app);

        petMapper.updateStatus(dto.getPetId(), "pending");
        log.info("领养申请提交: userId={}, petId={}", userId, dto.getPetId());
        return app;
    }

    public List<AdoptionApplication> getMyApplications(Long userId) {
        return adoptionMapper.findByUserId(userId);
    }

    public AdoptionApplication getDetail(Long id) {
        AdoptionApplication app = adoptionMapper.findById(id);
        if (app == null) {
            throw new BusinessException("申请记录不存在");
        }
        return app;
    }

    @Transactional
    public void cancel(Long userId, Long id) {
        AdoptionApplication app = adoptionMapper.findById(id);
        if (app == null) {
            throw new BusinessException("申请记录不存在");
        }
        if (!app.getUserId().equals(userId)) {
            throw new BusinessException("无权操作此申请");
        }
        if (!"pending".equals(app.getStatus())) {
            throw new BusinessException("只能取消待审核的申请");
        }
        adoptionMapper.updateStatus(id, "cancelled");
        petMapper.updateStatus(app.getPetId(), "available");
        log.info("领养申请取消: id={}, userId={}", id, userId);
    }
}
