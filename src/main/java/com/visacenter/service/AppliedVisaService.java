package com.visacenter.service;

import com.visacenter.model.AppliedVisa;
import com.visacenter.repository.AppliedVisaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AppliedVisaService {

    private final AppliedVisaRepository appliedVisaRepository;

    public AppliedVisaService(AppliedVisaRepository appliedVisaRepository) {
        this.appliedVisaRepository = appliedVisaRepository;
    }

    public List<AppliedVisa> getAppliedVisasByEmail(String email, String searchParams) {
        if (searchParams != null && !searchParams.isBlank()) {
            return appliedVisaRepository.findByApplierEmailAndCountryRegexIgnoreCase(email, searchParams);
        }
        return appliedVisaRepository.findByApplierEmail(email);
    }

    public Map<String, Object> applyForVisa(AppliedVisa newAppliedVisa) {
        AppliedVisa saved = appliedVisaRepository.save(newAppliedVisa);
        return Map.of("acknowledged", true, "insertedId", saved.getId());
    }

    public Map<String, Object> deleteAppliedVisa(String id) {
        boolean exists = appliedVisaRepository.existsById(id);
        if (exists) {
            appliedVisaRepository.deleteById(id);
            return Map.of("acknowledged", true, "deletedCount", 1);
        }
        return Map.of("acknowledged", true, "deletedCount", 0);
    }
}

