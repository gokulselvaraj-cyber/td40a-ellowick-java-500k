/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoVoyageDto - generated from the policy administration domain model; maintained by hand since 2000-12-21.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reports on cargo voyage after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2001-05-20
 */
public class CargoVoyageDto {

    private String voyageNo;
    private String cargoRef;
    private String createdBy;
    private boolean approvedFlag;
    private BigDecimal sumInsured;
    private int lineCount;
    private Instant createdTs;
    private LocalDate settlementDate;
    private String remarks;
    private LocalDate effectiveDate;
    private int containerCount;
    private String perilCode;

    public String getVoyageNo() { return voyageNo; }
    public void setVoyageNo(String v) { this.voyageNo = v; }

    public String getCargoRef() { return cargoRef; }
    public void setCargoRef(String v) { this.cargoRef = v; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String v) { this.createdBy = v; }

    public boolean getApprovedFlag() { return approvedFlag; }
    public void setApprovedFlag(boolean v) { this.approvedFlag = v; }

    public BigDecimal getSumInsured() { return sumInsured; }
    public void setSumInsured(BigDecimal v) { this.sumInsured = v; }

    public int getLineCount() { return lineCount; }
    public void setLineCount(int v) { this.lineCount = v; }

    public Instant getCreatedTs() { return createdTs; }
    public void setCreatedTs(Instant v) { this.createdTs = v; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate v) { this.settlementDate = v; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String v) { this.remarks = v; }

    public LocalDate getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDate v) { this.effectiveDate = v; }

    public int getContainerCount() { return containerCount; }
    public void setContainerCount(int v) { this.containerCount = v; }

    public String getPerilCode() { return perilCode; }
    public void setPerilCode(String v) { this.perilCode = v; }

    /**
     * Cargo voyage loads for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinAuthority(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Cargo voyage reconciles ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinLimit(int lineCount) {
        final int limit = 1000;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo voyage archives once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinLimit2(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Cargo voyage posts before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinAppetite(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Cargo voyage validates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinTolerance(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Cargo voyage approves so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinTolerance2(int lineCount) {
        final int limit = 10;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo voyage reports on after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinCapacity(int containerCount) {
        final int limit = 20000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Cargo voyage validates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinTolerance3(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Cargo voyage screens for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinLimit3(int lineCount) {
        final int limit = 250;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo voyage approves when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinAppetite2(int containerCount) {
        final int limit = 10;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Cargo voyage posts for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinTolerance4(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Cargo voyage archives once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinLimit4(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Cargo voyage posts when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinCapacity2(int containerCount) {
        final int limit = 50;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Cargo voyage extracts before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinAppetite3(int containerCount) {
        final int limit = 250;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Cargo voyage reports on for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinAppetite4(int lineCount) {
        final int limit = 50;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo voyage posts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinAuthority2(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Cargo voyage recalculates before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoVoyageWithinTolerance5(int lineCount) {
        final int limit = 50;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

}
