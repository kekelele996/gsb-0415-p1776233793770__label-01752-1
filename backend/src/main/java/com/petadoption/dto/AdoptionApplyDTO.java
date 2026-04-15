package com.petadoption.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AdoptionApplyDTO {
    @NotNull(message = "宠物ID不能为空")
    private Long petId;

    @NotBlank(message = "领养理由不能为空")
    private String reason;

    private String experience;

    @NotBlank(message = "住房类型不能为空")
    private String housingType;

    public Long getPetId() { return petId; }
    public void setPetId(Long petId) { this.petId = petId; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }
    public String getHousingType() { return housingType; }
    public void setHousingType(String housingType) { this.housingType = housingType; }
}
