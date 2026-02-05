package com.synapx.service;

import com.synapx.model.ClaimData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ValidationService {
    public List<String> validate(ClaimData c) {

        List<String> missing = new ArrayList<>();

        // Policy
        if (isEmpty(c.getPolicyNumber())) missing.add("policyNumber");
        if (isEmpty(c.getPolicyholderName())) missing.add("policyholderName");

        // Incident
        if (isEmpty(c.getIncidentDate())) missing.add("incidentDate");
        if (isEmpty(c.getDescription())) missing.add("description");

        // Asset
        if (c.getEstimatedDamage() == null) missing.add("estimatedDamage");

        // Other
        if (isEmpty(c.getClaimType())) missing.add("claimType");

        return missing;
    }

    private boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}
