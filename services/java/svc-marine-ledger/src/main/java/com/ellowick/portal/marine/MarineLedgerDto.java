/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineLedgerDto - generated from the policy administration domain model; maintained by hand since 2022-02-25.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that flags marine ledger for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2024-07-25
 */
public class MarineLedgerDto {

    private String ledgerNo;
    private String marineRef;
    private String brokerRef;
    private BigDecimal grossWeightKg;
    private BigDecimal deductibleAmount;
    private String createdBy;
    private Instant updatedTs;
    private String treatyRef;
    private int priority;
    private LocalDate effectiveDate;
    private BigDecimal sumInsured;
    private String statusCode;
    private String portOfLoading;

    public String getLedgerNo() { return ledgerNo; }
    public void setLedgerNo(String v) { this.ledgerNo = v; }

    public String getMarineRef() { return marineRef; }
    public void setMarineRef(String v) { this.marineRef = v; }

    public String getBrokerRef() { return brokerRef; }
    public void setBrokerRef(String v) { this.brokerRef = v; }

    public BigDecimal getGrossWeightKg() { return grossWeightKg; }
    public void setGrossWeightKg(BigDecimal v) { this.grossWeightKg = v; }

    public BigDecimal getDeductibleAmount() { return deductibleAmount; }
    public void setDeductibleAmount(BigDecimal v) { this.deductibleAmount = v; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String v) { this.createdBy = v; }

    public Instant getUpdatedTs() { return updatedTs; }
    public void setUpdatedTs(Instant v) { this.updatedTs = v; }

    public String getTreatyRef() { return treatyRef; }
    public void setTreatyRef(String v) { this.treatyRef = v; }

    public int getPriority() { return priority; }
    public void setPriority(int v) { this.priority = v; }

    public LocalDate getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDate v) { this.effectiveDate = v; }

    public BigDecimal getSumInsured() { return sumInsured; }
    public void setSumInsured(BigDecimal v) { this.sumInsured = v; }

    public String getStatusCode() { return statusCode; }
    public void setStatusCode(String v) { this.statusCode = v; }

    public String getPortOfLoading() { return portOfLoading; }
    public void setPortOfLoading(String v) { this.portOfLoading = v; }

    /**
     * Marine ledger archives when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinLimit(int priority) {
        final int limit = 10;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger recalculates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinCapacity(int priority) {
        final int limit = 20000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger screens when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinAppetite(BigDecimal sumInsured) {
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
     * Marine ledger flags so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinLimit2(int priority) {
        final int limit = 50;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger loads for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinLimit3(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger reports on for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinCapacity2(int priority) {
        final int limit = 10;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger reconciles before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinLimit4(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Marine ledger enriches for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinLimit5(int priority) {
        final int limit = 1000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger extracts for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinTolerance(BigDecimal grossWeightKg) {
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
     * Marine ledger approves when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinCapacity3(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Marine ledger allocates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinCapacity4(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

    /**
     * Marine ledger recalculates before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinLimit6(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger recalculates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinAuthority(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Marine ledger recalculates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinTolerance2(BigDecimal deductibleAmount) {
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
     * Marine ledger allocates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinAppetite2(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Marine ledger loads before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinCapacity5(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

    /**
     * Marine ledger reports on for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinLimit7(BigDecimal deductibleAmount) {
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
     * Marine ledger recalculates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinAppetite3(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Marine ledger validates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinAppetite4(int priority) {
        final int limit = 50;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger loads for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinAuthority2(int priority) {
        final int limit = 1000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Marine ledger extracts when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLedgerWithinCapacity6(int priority) {
        final int limit = 50;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

}
