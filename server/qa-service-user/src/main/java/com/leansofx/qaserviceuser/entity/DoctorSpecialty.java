package com.leansofx.qaserviceuser.entity;

import javax.persistence.*;

@Entity
@Table(name = "doctor_specialty")
public class DoctorSpecialty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "doctor_id", length = 20, nullable = false)
    private String doctorId;

    @Column(name = "specialty", length = 50, nullable = false)
    private String specialty;

    @Column(name = "specialty_en", length = 50, nullable = false)
    private String specialtyEn;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public String getSpecialtyEn() { return specialtyEn; }
    public void setSpecialtyEn(String specialtyEn) { this.specialtyEn = specialtyEn; }
}