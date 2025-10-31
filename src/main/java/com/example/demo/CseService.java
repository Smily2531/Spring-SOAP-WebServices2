package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class CseService {
    private final StudentRepo repo;

    public CseService(StudentRepo repo) {
        this.repo = repo;
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }
}
