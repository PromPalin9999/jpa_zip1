package com.cybersoft.jpa_zip1.repository;


import com.cybersoft.jpa_zip1.entity.CourseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface CourseRepository extends JpaRepository<CourseEntity, Integer> {

    @Query("SELECT c FROM courses c WHERE c.duration > :hours")
    Page<CourseEntity> findCoursesLongerThan(@Param("hours") Double durationGreaterThan, Pageable pageable);
}
