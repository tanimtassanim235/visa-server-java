package com.visacenter.controller;

import com.visacenter.model.AppliedVisa;
import com.visacenter.service.AppliedVisaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/appliedVisa")
public class AppliedVisaController {

    private final AppliedVisaService appliedVisaService;

    public AppliedVisaController(AppliedVisaService appliedVisaService) {
        this.appliedVisaService = appliedVisaService;
    }

    @GetMapping("/{email}")
    public List<AppliedVisa> getAppliedVisasByEmail(
            @PathVariable String email,
            @RequestParam(required = false) String searchParams) {
        return appliedVisaService.getAppliedVisasByEmail(email, searchParams);
    }

    @PostMapping
    public Map<String, Object> applyForVisa(@RequestBody AppliedVisa newAppliedVisa) {
        return appliedVisaService.applyForVisa(newAppliedVisa);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> deleteAppliedVisa(@PathVariable String id) {
        return appliedVisaService.deleteAppliedVisa(id);
    }
}

