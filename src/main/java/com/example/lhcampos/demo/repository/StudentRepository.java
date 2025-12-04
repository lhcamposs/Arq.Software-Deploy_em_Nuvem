package com.example.lhcampos.demo.repository;

import com.example.lhcampos.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Método customizado para buscar por email, se necessário
    // Optional<Student> findByEmail(String email);
}
