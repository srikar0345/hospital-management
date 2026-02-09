package com.hospital.controller;

import com.hospital.api.ApiResponse;
import com.hospital.dto.PatientRequest;
import com.hospital.dto.PatientResponse;
import com.hospital.dto.PatientUpdateRequest;
import com.hospital.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) { this.service = service; }

    @PostMapping
    public ApiResponse<PatientResponse> create(@Valid @RequestBody PatientRequest request) {
        return new ApiResponse<>(201, "patient created successfully", service.savePatient(request));
    }

    @PostMapping("/bulk")
    public ApiResponse<List<PatientResponse>> createBulk(@Valid @RequestBody List<PatientRequest> requests) {
        return new ApiResponse<>(200, "patients created successfully", service.saveAllPatients(requests));
    }

    @GetMapping
    public ApiResponse<List<PatientResponse>> getAll() {
        return new ApiResponse<>(200, "patients fetched successfully", service.getAllPatients());
    }

    @PutMapping("/{id}")
    public PatientResponse update(@PathVariable int id, @Valid @RequestBody PatientUpdateRequest request) {
        return service.updatePatient(id, request);
    }

    @GetMapping("/paged")
    public ApiResponse<Page<PatientResponse>> getPatientsPaginated(@RequestParam int page, @RequestParam int size) {
        return new ApiResponse<>(200, "Patients fetched with pagination", service.getPatientsPaginated(page, size));
    }
}