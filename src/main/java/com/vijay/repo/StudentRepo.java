package com.vijay.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vijay.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

}
