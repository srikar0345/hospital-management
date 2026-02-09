package com.hospital.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class Doctor implements Staff {
    public Doctor() { System.out.println("Doctor constructor created"); }

    @PostConstruct
    public void init() { System.out.println("Doctor @PostConstruct initialization"); }

    @Override
    public void assist() { System.out.println("Doctor is assisting patient"); }

    @PreDestroy
    public void preDestroy() { System.out.println("Doctor preDestroy cleanup"); }
}