/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageAllocationDto - generated from the policy administration domain model; maintained by hand since 2001-09-12.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that flags storage allocation when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2023-08-14
 */
public class StorageAllocationDto {

    private String allocationNo;
    private String storageRef;
    private Instant updatedTs;
    private BigDecimal grossWeightKg;
    private String voyageRef;
    private BigDecimal taxAmount;
    private String surveyorRef;
    private String insuredName;
    private BigDecimal netAmount;
    private BigDecimal ratePct;
    private LocalDate expiryDate;
    private LocalDate settlementDate;

    public String getAllocationNo() { return allocationNo; }
    public void setAllocationNo(String v) { this.allocationNo = v; }

    public String getStorageRef() { return storageRef; }
    public void setStorageRef(String v) { this.storageRef = v; }

    public Instant getUpdatedTs() { return updatedTs; }
    public void setUpdatedTs(Instant v) { this.updatedTs = v; }

    public BigDecimal getGrossWeightKg() { return grossWeightKg; }
    public void setGrossWeightKg(BigDecimal v) { this.grossWeightKg = v; }

    public String getVoyageRef() { return voyageRef; }
    public void setVoyageRef(String v) { this.voyageRef = v; }

    public BigDecimal getTaxAmount() { return taxAmount; }
    public void setTaxAmount(BigDecimal v) { this.taxAmount = v; }

    public String getSurveyorRef() { return surveyorRef; }
    public void setSurveyorRef(String v) { this.surveyorRef = v; }

    public String getInsuredName() { return insuredName; }
    public void setInsuredName(String v) { this.insuredName = v; }

    public BigDecimal getNetAmount() { return netAmount; }
    public void setNetAmount(BigDecimal v) { this.netAmount = v; }

    public BigDecimal getRatePct() { return ratePct; }
    public void setRatePct(BigDecimal v) { this.ratePct = v; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate v) { this.expiryDate = v; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate v) { this.settlementDate = v; }

    /**
     * Storage allocation posts after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageAllocationWithinLimit(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage allocation reports on for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageAllocationWithinAppetite(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Storage allocation re-rates before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageAllocationWithinAuthority(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

    /**
     * Storage allocation enriches when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageAllocationWithinCapacity(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

    /**
     * Storage allocation approves for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageAllocationWithinLimit2(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

}
