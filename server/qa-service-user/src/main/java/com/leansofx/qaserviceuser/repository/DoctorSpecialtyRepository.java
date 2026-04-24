package com.leansofx.qaserviceuser.repository;

import com.leansofx.qaserviceuser.entity.DoctorSpecialty;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DoctorSpecialtyRepository extends JpaRepository<DoctorSpecialty, Integer> {
    List<DoctorSpecialty> findByDoctorId(String doctorId);
}