package com.hospital.service;

import org.springframework.stereotype.Component;

@Component
public class Nurse implements Staff {
    public Nurse() { System.out.println("Nurse bean created"); }

    @Override
    public void assist() { System.out.println("Nurse is assisting patient"); }
}