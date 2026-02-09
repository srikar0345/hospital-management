package com.hospital.service;

import com.hospital.dto.PatientRequest;
import com.hospital.dto.PatientResponse;
import com.hospital.dto.PatientUpdateRequest;
import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public PatientResponse savePatient(PatientRequest request) {
        Patient patient = new Patient(request.getName(), request.getDisease());
        Patient saved = repository.save(patient);
        return mapToResponse(saved);
    }

    public List<PatientResponse> saveAllPatients(List<PatientRequest> requests) {
        List<Patient> patients = requests.stream()
                .map(r -> new Patient(r.getName(), r.getDisease()))
                .toList();

        return repository.saveAll(patients)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<PatientResponse> getAllPatients() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public PatientResponse getPatientById(Integer id) {
        Patient patient = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return mapToResponse(patient);
    }

    @Transactional
    public PatientResponse updatePatient(Integer id, PatientUpdateRequest request) {
        Patient patient = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        patient.setName(request.getName());
        patient.setDisease(request.getDisease());

        return mapToResponse(patient);
    }

    public void deletePatient(Integer id) {
        repository.deleteById(id);
    }

    public Page<PatientResponse> getPatientsPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable).map(this::mapToResponse);
    }

    private PatientResponse mapToResponse(Patient patient) {
        PatientResponse response = new PatientResponse();
        response.setId(patient.getId());
        response.setName(patient.getName());
        response.setDisease(patient.getDisease());
        return response;
    }
}