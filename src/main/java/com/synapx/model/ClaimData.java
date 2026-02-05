package com.synapx.model;

import lombok.Data;

public class ClaimData {
    // Policy
    private String policyNumber;
    private String policyholderName;
    private String effectiveDates;

    // Incident
    private String incidentDate;
    private String incidentTime;
    private String location;
    private String description;

    // Asset
    private String assetType;
    private String assetId;
    private Double estimatedDamage;

    // Other
    private String claimType;
    private String attachments;
    private Double initialEstimate;

    public ClaimData() {
    }

    public String getPolicyholderName() {
        return policyholderName;
    }

    public void setPolicyholderName(String policyholderName) {
        this.policyholderName = policyholderName;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getEffectiveDates() {
        return effectiveDates;
    }

    public void setEffectiveDates(String effectiveDates) {
        this.effectiveDates = effectiveDates;
    }

    public String getIncidentDate() {
        return incidentDate;
    }

    public void setIncidentDate(String incidentDate) {
        this.incidentDate = incidentDate;
    }

    public String getIncidentTime() {
        return incidentTime;
    }

    public void setIncidentTime(String incidentTime) {
        this.incidentTime = incidentTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAssetType() {
        return assetType;
    }

    public void setAssetType(String assetType) {
        this.assetType = assetType;
    }

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public Double getEstimatedDamage() {
        return estimatedDamage;
    }

    public void setEstimatedDamage(Double estimatedDamage) {
        this.estimatedDamage = estimatedDamage;
    }

    public String getClaimType() {
        return claimType;
    }

    public void setClaimType(String claimType) {
        this.claimType = claimType;
    }

    public String getAttachments() {
        return attachments;
    }

    public void setAttachments(String attachments) {
        this.attachments = attachments;
    }

    public Double getInitialEstimate() {
        return initialEstimate;
    }

    public void setInitialEstimate(Double initialEstimate) {
        this.initialEstimate = initialEstimate;
    }
}
