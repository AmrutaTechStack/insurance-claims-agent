package com.synapx.service;

import com.synapx.model.ClaimData;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class FieldExtractionService {
    public ClaimData extract(String text) {

        ClaimData c = new ClaimData();

        c.setPolicyNumber(find(text, "Policy Number:\\s*(.*)"));
        c.setPolicyholderName(find(text, "Policyholder Name:\\s*(.*)"));
        c.setEffectiveDates(find(text, "Effective Dates:\\s*(.*)"));

        c.setIncidentDate(find(text, "Date:\\s*(.*)"));
        c.setIncidentTime(find(text, "Time:\\s*(.*)"));
        c.setLocation(find(text, "Location:\\s*(.*)"));
        c.setDescription(find(text, "Description:\\s*(.*)"));

        c.setAssetType(find(text, "Asset Type:\\s*(.*)"));
        c.setAssetId(find(text, "Asset ID:\\s*(.*)"));

        String damage = find(text, "Estimated Damage:\\s*(\\d+)");
        if (damage != null) c.setEstimatedDamage(Double.parseDouble(damage));

        c.setClaimType(find(text, "Claim Type:\\s*(.*)"));

        return c;
    }

    private String find(String text, String regex) {
        Matcher m = Pattern.compile(regex, Pattern.CASE_INSENSITIVE).matcher(text);
        return m.find() ? m.group(1).trim() : null;
    }
}
