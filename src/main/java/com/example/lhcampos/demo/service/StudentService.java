package com.example.lhcampos.demo.service;

import com.example.lhcampos.demo.model.Student;
import com.example.lhcampos.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired // Injeção de dependência do repositório
    private StudentRepository repository;

    public Student registerStudent(Student student) {
        // Regra de negócio: Se nenhum perfil de acessibilidade for enviado,
        // cria um padrão (sem modificações).
        if (student.getAccessibilityProfile() == null) {
            throw new IllegalArgumentException("O perfil de acessibilidade é obrigatório para garantir a experiência do usuário.");
        }
        return repository.save(student);
    }

    public Student findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudante não encontrado"));
    }
}