package com.synapx.service;

import com.synapx.model.ClaimData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoutingService {
    public String route(ClaimData c, List<String> missing, StringBuilder reason) {

        // Rule 1 → missing fields
        if (!missing.isEmpty()) {
            reason.append("Mandatory fields missing");
            return "Manual Review";
        }

        // Rule 2 → fraud keywords
        if (c.getDescription() != null &&
                c.getDescription().toLowerCase().matches(".*(fraud|staged|inconsistent).*")) {
            reason.append("Fraud keywords detected");
            return "Investigation Flag";
        }

        // Rule 3 → injury
        if ("injury".equalsIgnoreCase(c.getClaimType())) {
            reason.append("Injury claim requires specialist");
            return "Specialist Queue";
        }

        // Rule 4 → fast track
        if (c.getEstimatedDamage() != null && c.getEstimatedDamage() < 25000) {
            reason.append("Damage below 25k threshold");
            return "Fast-track";
        }

        // default
        reason.append("Default routing");
        return "Manual Review";
    }
}
