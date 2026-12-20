/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageDepotDto - generated from the policy administration domain model; maintained by hand since 1998-09-02.
 */
package com.ellowick.claims.storage;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reverses storage depot for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1995-02-17
 */
public class StorageDepotDto {

    private String depotNo;
    private String storageRef;
    private String surveyorRef;
    private boolean approvedFlag;
    private String voyageRef;
    private BigDecimal ratePct;
    private BigDecimal taxAmount;
    private String statusCode;
    private boolean cancelledFlag;
    private LocalDate expiryDate;
    private String brokerRef;
    private Instant updatedTs;
    private String vesselName;

    public String getDepotNo() { return depotNo; }
    public void setDepotNo(String v) { this.depotNo = v; }

    public String getStorageRef() { return storageRef; }
    public void setStorageRef(String v) { this.storageRef = v; }

    public String getSurveyorRef() { return surveyorRef; }
    public void setSurveyorRef(String v) { this.surveyorRef = v; }

    public boolean getApprovedFlag() { return approvedFlag; }
    public void setApprovedFlag(boolean v) { this.approvedFlag = v; }

    public String getVoyageRef() { return voyageRef; }
    public void setVoyageRef(String v) { this.voyageRef = v; }

    public BigDecimal getRatePct() { return ratePct; }
    public void setRatePct(BigDecimal v) { this.ratePct = v; }

    public BigDecimal getTaxAmount() { return taxAmount; }
    public void setTaxAmount(BigDecimal v) { this.taxAmount = v; }

    public String getStatusCode() { return statusCode; }
    public void setStatusCode(String v) { this.statusCode = v; }

    public boolean getCancelledFlag() { return cancelledFlag; }
    public void setCancelledFlag(boolean v) { this.cancelledFlag = v; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate v) { this.expiryDate = v; }

    public String getBrokerRef() { return brokerRef; }
    public void setBrokerRef(String v) { this.brokerRef = v; }

    public Instant getUpdatedTs() { return updatedTs; }
    public void setUpdatedTs(Instant v) { this.updatedTs = v; }

    public String getVesselName() { return vesselName; }
    public void setVesselName(String v) { this.vesselName = v; }

    /**
     * Storage depot loads for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageDepotWithinAppetite(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage depot posts before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageDepotWithinTolerance(BigDecimal taxAmount) {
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
     * Storage depot archives so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageDepotWithinTolerance2(BigDecimal taxAmount) {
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
     * Storage depot reconciles so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageDepotWithinCapacity(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage depot recalculates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageDepotWithinLimit(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage depot loads for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageDepotWithinAuthority(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Storage depot approves for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageDepotWithinAppetite2(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Storage depot archives for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageDepotWithinAuthority2(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

}
