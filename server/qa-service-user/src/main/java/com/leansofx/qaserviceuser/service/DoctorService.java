package com.leansofx.qaserviceuser.service;

import com.leansofx.qaserviceuser.dto.DoctorDTO;
import com.leansofx.qaserviceuser.entity.Doctor;
import com.leansofx.qaserviceuser.entity.DoctorSpecialty;
import com.leansofx.qaserviceuser.repository.DoctorRepository;
import com.leansofx.qaserviceuser.repository.DoctorSpecialtyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final DoctorSpecialtyRepository specialtyRepository;

    public DoctorService(DoctorRepository doctorRepository, DoctorSpecialtyRepository specialtyRepository) {
        this.doctorRepository = doctorRepository;
        this.specialtyRepository = specialtyRepository;
    }

    public List<DoctorDTO> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<DoctorDTO> getActiveDoctors() {
        return doctorRepository.findByIsActiveTrue().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private DoctorDTO toDTO(Doctor doctor) {
        DoctorDTO dto = new DoctorDTO();
        dto.setId(doctor.getId());
        dto.setUsername(doctor.getUsername());
        dto.setName(doctor.getName());
        dto.setNameEn(doctor.getNameEn());
        dto.setTitle(doctor.getTitle());
        dto.setTitleEn(doctor.getTitleEn());
        dto.setDepartment(doctor.getDepartment());
        dto.setDepartmentEn(doctor.getDepartmentEn());
        dto.setAvatar(doctor.getAvatar());
        dto.setExperience(doctor.getExperience());
        dto.setExperienceEn(doctor.getExperienceEn());
        dto.setIsActive(doctor.getIsActive());

        List<DoctorSpecialty> specialties = specialtyRepository.findByDoctorId(doctor.getId());
        dto.setSpecialties(specialties.stream().map(DoctorSpecialty::getSpecialty).collect(Collectors.toList()));
        dto.setSpecialtiesEn(specialties.stream().map(DoctorSpecialty::getSpecialtyEn).collect(Collectors.toList()));

        return dto;
    }
}