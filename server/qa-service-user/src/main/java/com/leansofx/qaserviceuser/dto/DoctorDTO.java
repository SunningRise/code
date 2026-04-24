package com.leansofx.qaserviceuser.dto;

import java.util.List;

public class DoctorDTO {
    private String id;
    private String username;
    private String name;
    private String nameEn;
    private String title;
    private String titleEn;
    private String department;
    private String departmentEn;
    private String avatar;
    private String experience;
    private String experienceEn;
    private List<String> specialties;
    private List<String> specialtiesEn;
    private Boolean isActive;

    public DoctorDTO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getNameEn() { return nameEn; }
    public void setNameEn(String nameEn) { this.nameEn = nameEn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTitleEn() { return titleEn; }
    public void setTitleEn(String titleEn) { this.titleEn = titleEn; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDepartmentEn() { return departmentEn; }
    public void setDepartmentEn(String departmentEn) { this.departmentEn = departmentEn; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getExperienceEn() { return experienceEn; }
    public void setExperienceEn(String experienceEn) { this.experienceEn = experienceEn; }

    public List<String> getSpecialties() { return specialties; }
    public void setSpecialties(List<String> specialties) { this.specialties = specialties; }

    public List<String> getSpecialtiesEn() { return specialtiesEn; }
    public void setSpecialtiesEn(List<String> specialtiesEn) { this.specialtiesEn = specialtiesEn; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}