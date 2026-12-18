package com.cybersoft.jpa_zip1.repository;

import com.cybersoft.jpa_zip1.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Integer>, JpaSpecificationExecutor<StudentEntity> {

    @Query("SELECT s FROM students s WHERE s.name LIKE %:keyword%")
    List<StudentEntity> searchByName(@Param("keyword") String keyword);
}
