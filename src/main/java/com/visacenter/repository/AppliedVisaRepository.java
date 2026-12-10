package com.visacenter.repository;

import com.visacenter.model.AppliedVisa;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppliedVisaRepository extends MongoRepository<AppliedVisa, String> {
    List<AppliedVisa> findByApplierEmail(String applierEmail);
    List<AppliedVisa> findByApplierEmailAndCountryRegexIgnoreCase(String applierEmail, String country);
}

