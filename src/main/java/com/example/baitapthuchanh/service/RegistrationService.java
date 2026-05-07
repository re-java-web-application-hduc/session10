package com.example.baitapthuchanh.service;

import com.example.baitapthuchanh.model.Registration;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RegistrationService {
    private static List<Registration> registrations = new ArrayList<>();
    private static int nextId = 1;

    public void add(Registration registration) {
        registration.setId(nextId++);
        registrations.add(registration);
    }

    public List<Registration> getAll() {
        return registrations;
    }
}
