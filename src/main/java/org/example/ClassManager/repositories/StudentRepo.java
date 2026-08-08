package org.example.ClassManager.repositories;

import org.example.ClassManager.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Integer> {
}