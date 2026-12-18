package com.cybersoft.jpa_zip1.repository;

import com.cybersoft.jpa_zip1.entity.RegistrationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegistrationRepository extends JpaRepository<RegistrationEntity, Integer> {

    List<RegistrationEntity> findByStudentsId(Integer studentId);

    List<RegistrationEntity> findByCoursesId(Integer courseId);

    Optional<RegistrationEntity> findByStudentsIdAndCoursesId(Integer studentId, Integer courseId);

    boolean existsByStudentsIdAndCoursesId(Integer studentId, Integer courseId);
}
