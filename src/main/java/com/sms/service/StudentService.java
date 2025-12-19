package com.sms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sms.model.Student;
import com.sms.repository.StudentRepository;

@Service
public class StudentService {

	private final StudentRepository repo;

	public StudentService(StudentRepository repo) {
		this.repo = repo;
	}

	public Student save(Student student) {
		return repo.save(student);
	}

	public List<Student> getAll() {
		return repo.findAll();
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}
}
