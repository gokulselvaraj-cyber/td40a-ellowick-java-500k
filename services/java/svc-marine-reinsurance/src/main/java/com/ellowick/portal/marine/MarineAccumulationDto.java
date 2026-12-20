/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineAccumulationDto - generated from the policy administration domain model; maintained by hand since 2010-07-26.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that approves marine accumulation when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1997-08-23
 */
public class MarineAccumulationDto {

    private String accumulationNo;
    private String marineRef;
    private LocalDate settlementDate;
    private Instant updatedTs;
    private String countryCode;
    private BigDecimal deductibleAmount;
    private String contactEmail;
    private String surveyorRef;
    private String vesselName;
    private String insuredName;
    private BigDecimal taxAmount;
    private String createdBy;
    private String perilCode;

    public String getAccumulationNo() { return accumulationNo; }
    public void setAccumulationNo(String v) { this.accumulationNo = v; }

    public String getMarineRef() { return marineRef; }
    public void setMarineRef(String v) { this.marineRef = v; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate v) { this.settlementDate = v; }

    public Instant getUpdatedTs() { return updatedTs; }
    public void setUpdatedTs(Instant v) { this.updatedTs = v; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String v) { this.countryCode = v; }

    public BigDecimal getDeductibleAmount() { return deductibleAmount; }
    public void setDeductibleAmount(BigDecimal v) { this.deductibleAmount = v; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String v) { this.contactEmail = v; }

    public String getSurveyorRef() { return surveyorRef; }
    public void setSurveyorRef(String v) { this.surveyorRef = v; }

    public String getVesselName() { return vesselName; }
    public void setVesselName(String v) { this.vesselName = v; }

    public String getInsuredName() { return insuredName; }
    public void setInsuredName(String v) { this.insuredName = v; }

    public BigDecimal getTaxAmount() { return taxAmount; }
    public void setTaxAmount(BigDecimal v) { this.taxAmount = v; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String v) { this.createdBy = v; }

    public String getPerilCode() { return perilCode; }
    public void setPerilCode(String v) { this.perilCode = v; }

    /**
     * Marine accumulation recalculates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinLimit(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation reports on before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinLimit2(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation re-rates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinAuthority(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation archives so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinLimit3(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation approves for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinCapacity(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation recalculates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinTolerance(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation validates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinLimit4(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation reconciles once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinAppetite(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation loads for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinAuthority2(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Marine accumulation flags for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineAccumulationWithinTolerance2(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

}
