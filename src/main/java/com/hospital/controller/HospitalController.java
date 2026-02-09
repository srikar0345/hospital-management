package com.hospital.controller;

import com.hospital.service.HospitalService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HospitalController {
    private HospitalService hospitalService;
    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }
    @GetMapping("/care")
    public String provideCare(){
        hospitalService.provideCare();
        return "patient care provided";
    }

}
