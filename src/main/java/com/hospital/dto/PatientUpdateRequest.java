package com.hospital.dto;

import jakarta.validation.constraints.NotBlank;

public class PatientUpdateRequest {
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Disease is required")
    private String disease;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }
}
