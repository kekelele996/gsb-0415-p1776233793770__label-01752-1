package com.petadoption.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class PetQueryDTO {
    private String breed;

    @Min(value = 0, message = "最小年龄不能为负数")
    private Integer minAge;

    @Min(value = 0, message = "最大年龄不能为负数")
    private Integer maxAge;

    private String gender;
    private String keyword;

    @Min(value = 1, message = "页码最小为1")
    private Integer page = 1;

    @Min(value = 1, message = "每页条数最小为1")
    @Max(value = 100, message = "每页条数最大为100")
    private Integer size = 12;

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }
    public Integer getMinAge() { return minAge; }
    public void setMinAge(Integer minAge) { this.minAge = minAge; }
    public Integer getMaxAge() { return maxAge; }
    public void setMaxAge(Integer maxAge) { this.maxAge = maxAge; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }
    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }

    public int getOffset() { return (page - 1) * size; }
}
