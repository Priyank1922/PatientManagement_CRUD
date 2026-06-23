package com.example.patient.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.patient.entity.Patient;
import com.example.patient.service.PatientService;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@RestController
@AllArgsConstructor
@NoArgsConstructor
@RequestMapping("/patient")
public class PatientController {
	@Autowired
	public PatientService service;

	@GetMapping
	public List<Patient> GetAll() {
		return service.GetAll();
	}

	@GetMapping("/{id}")
	public Patient GetOne(@PathVariable Long id) {
		return service.GetOne(id);
	}

	@PostMapping
	public Patient createPatient(@RequestBody Patient p) {
		return service.CreatePatient(p);

	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		service.DeletePatient(id);
	}
}
