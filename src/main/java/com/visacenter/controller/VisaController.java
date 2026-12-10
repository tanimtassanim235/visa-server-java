package com.visacenter.controller;

import com.visacenter.model.Visa;
import com.visacenter.service.VisaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class VisaController {

    private final VisaService visaService;

    public VisaController(VisaService visaService) {
        this.visaService = visaService;
    }

    @GetMapping("/")
    public String healthCheck() {
        return "Visa server is running";
    }

    @GetMapping("/visas")
    public List<Visa> getLatestVisas() {
        return visaService.getLatestVisas();
    }

    @GetMapping("/visa")
    public List<Visa> getAllVisas(@RequestParam(required = false) String searchParams) {
        return visaService.getAllVisas(searchParams);
    }

    @GetMapping("/visa/{id}")
    public ResponseEntity<Visa> getVisaById(@PathVariable String id) {
        return visaService.getVisaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/visa")
    public Map<String, Object> createVisa(@RequestBody Visa newVisa) {
        return visaService.createVisa(newVisa);
    }

    @GetMapping("/addedvisas/{email}")
    public List<Visa> getAddedVisasByEmail(@PathVariable String email) {
        return visaService.getVisasByCreatorEmail(email);
    }

    @PutMapping("/addedvisas/{id}")
    public Map<String, Object> updateVisa(@PathVariable String id, @RequestBody Visa updatedVisa) {
        return visaService.updateVisa(id, updatedVisa);
    }

    @DeleteMapping("/addedvisas/{id}")
    public Map<String, Object> deleteAddedVisa(@PathVariable String id) {
        return visaService.deleteVisa(id);
    }
}

