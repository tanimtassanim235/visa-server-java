package com.visacenter.service;

import com.visacenter.model.Visa;
import com.visacenter.repository.VisaRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class VisaService {

    private final VisaRepository visaRepository;

    public VisaService(VisaRepository visaRepository) {
        this.visaRepository = visaRepository;
    }

    public List<Visa> getLatestVisas() {
        return visaRepository.findTop6ByOrderByTimestampDesc();
    }

    public List<Visa> getAllVisas(String searchParams) {
        if (searchParams != null && !searchParams.isBlank()) {
            return visaRepository.findByVisaRegexIgnoreCase(searchParams);
        }
        return visaRepository.findAll();
    }

    public Optional<Visa> getVisaById(String id) {
        return visaRepository.findById(id);
    }

    public List<Visa> getVisasByCreatorEmail(String email) {
        return visaRepository.findByCreatedEmail(email);
    }

    public Map<String, Object> createVisa(Visa newVisa) {
        newVisa.setTimestamp(new Date());
        Visa saved = visaRepository.save(newVisa);
        return Map.of("acknowledged", true, "insertedId", saved.getId());
    }

    public Map<String, Object> updateVisa(String id, Visa updatedVisa) {
        Visa visa = visaRepository.findById(id).orElse(new Visa());
        visa.setId(id);
        visa.setName(updatedVisa.getName());
        visa.setImage(updatedVisa.getImage());
        visa.setVisa(updatedVisa.getVisa());
        visa.setTime(updatedVisa.getTime());
        visa.setAge(updatedVisa.getAge());
        visa.setDescription(updatedVisa.getDescription());
        visa.setFee(updatedVisa.getFee());
        visa.setValidity(updatedVisa.getValidity());
        visa.setMethod(updatedVisa.getMethod());
        visa.setReqDoc(updatedVisa.getReqDoc());
        visa.setCreatedEmail(updatedVisa.getCreatedEmail());
        visaRepository.save(visa);
        return Map.of("acknowledged", true, "modifiedCount", 1);
    }

    public Map<String, Object> deleteVisa(String id) {
        boolean exists = visaRepository.existsById(id);
        if (exists) {
            visaRepository.deleteById(id);
            return Map.of("acknowledged", true, "deletedCount", 1);
        }
        return Map.of("acknowledged", true, "deletedCount", 0);
    }
}

