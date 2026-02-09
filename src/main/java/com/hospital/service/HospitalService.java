package com.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HospitalService {
    private final Staff staff;

    @Autowired
    public HospitalService(Staff staff) {
        this.staff = staff;
        System.out.println("Hospital Service bean created");
    }

    public void provideCare() {
        staff.assist();
    }
}