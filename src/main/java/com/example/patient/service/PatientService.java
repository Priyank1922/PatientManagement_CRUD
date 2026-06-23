package com.example.patient.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.patient.entity.Patient;
import com.example.patient.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
	public PatientRepository repo;

	public List<Patient> GetAll() {
		return repo.findAll();
	}

	public Patient GetOne(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
	}

	public Patient CreatePatient(Patient p) {
		return repo.save(p);
	}

	public void DeletePatient(Long id) {
		repo.deleteById(id);
		;
	}
}
