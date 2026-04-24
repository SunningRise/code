package com.leansofx.qaserviceuser.entity;

import javax.persistence.*;

@Entity
@Table(name = "doctor")
public class Doctor {

    @Id
    @Column(name = "id", length = 20)
    private String id;

    @Column(name = "username", length = 50, nullable = false)
    private String username;

    @Column(name = "password", length = 100, nullable = false)
    private String password;

    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @Column(name = "name_en", length = 50, nullable = false)
    private String nameEn;

    @Column(name = "title", length = 50, nullable = false)
    private String title;

    @Column(name = "title_en", length = 50, nullable = false)
    private String titleEn;

    @Column(name = "department", length = 50, nullable = false)
    private String department;

    @Column(name = "department_en", length = 50, nullable = false)
    private String departmentEn;

    @Column(name = "avatar", length = 255, nullable = false)
    private String avatar;

    @Column(name = "experience", length = 100, nullable = false)
    private String experience;

    @Column(name = "experience_en", length = 100, nullable = false)
    private String experienceEn;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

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

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}