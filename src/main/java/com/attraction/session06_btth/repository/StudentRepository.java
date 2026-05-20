package com.attraction.session06_btth.repository;

import com.attraction.session06_btth.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
