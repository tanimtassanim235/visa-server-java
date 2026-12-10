package com.visacenter.repository;

import com.visacenter.model.Visa;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VisaRepository extends MongoRepository<Visa, String> {
    List<Visa> findByVisaRegexIgnoreCase(String visa);
    List<Visa> findByCreatedEmail(String createdEmail);
    List<Visa> findTop6ByOrderByTimestampDesc();
}

