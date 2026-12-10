package com.visacenter.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.HashMap;
import java.util.Map;

@Document(collection = "applied")
public class AppliedVisa {

    @Id
    @JsonProperty("_id")
    private String id;

    private String applierEmail;

    @Field("Country")
    @JsonProperty("Country")
    private String country;

    private Map<String, Object> extraFields = new HashMap<>();

    public AppliedVisa() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getApplierEmail() {
        return applierEmail;
    }

    public void setApplierEmail(String applierEmail) {
        this.applierEmail = applierEmail;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @JsonAnyGetter
    public Map<String, Object> getExtraFields() {
        return extraFields;
    }

    @JsonAnySetter
    public void setExtraField(String key, Object value) {
        this.extraFields.put(key, value);
    }
}

