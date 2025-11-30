package org.example.software_lab_8.Repository;

import org.example.software_lab_8.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}