/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoLedgerDto - generated from the policy administration domain model; maintained by hand since 2002-04-14.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that extracts cargo ledger so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2025-12-09
 */
public class CargoLedgerDto {

    private String ledgerNo;
    private String cargoRef;
    private String remarks;
    private Instant createdTs;
    private String portOfDischarge;
    private String statusCode;
    private int lineCount;
    private String cargoClass;
    private BigDecimal ratePct;
    private String treatyRef;
    private String contactEmail;
    private String brokerRef;
    private LocalDate settlementDate;

    public String getLedgerNo() { return ledgerNo; }
    public void setLedgerNo(String v) { this.ledgerNo = v; }

    public String getCargoRef() { return cargoRef; }
    public void setCargoRef(String v) { this.cargoRef = v; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String v) { this.remarks = v; }

    public Instant getCreatedTs() { return createdTs; }
    public void setCreatedTs(Instant v) { this.createdTs = v; }

    public String getPortOfDischarge() { return portOfDischarge; }
    public void setPortOfDischarge(String v) { this.portOfDischarge = v; }

    public String getStatusCode() { return statusCode; }
    public void setStatusCode(String v) { this.statusCode = v; }

    public int getLineCount() { return lineCount; }
    public void setLineCount(int v) { this.lineCount = v; }

    public String getCargoClass() { return cargoClass; }
    public void setCargoClass(String v) { this.cargoClass = v; }

    public BigDecimal getRatePct() { return ratePct; }
    public void setRatePct(BigDecimal v) { this.ratePct = v; }

    public String getTreatyRef() { return treatyRef; }
    public void setTreatyRef(String v) { this.treatyRef = v; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String v) { this.contactEmail = v; }

    public String getBrokerRef() { return brokerRef; }
    public void setBrokerRef(String v) { this.brokerRef = v; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate v) { this.settlementDate = v; }

    /**
     * Cargo ledger posts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinAppetite(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Cargo ledger archives for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinAuthority(BigDecimal ratePct) {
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
     * Cargo ledger archives once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinCapacity(BigDecimal ratePct) {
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
     * Cargo ledger extracts after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinAuthority2(int lineCount) {
        final int limit = 10;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo ledger allocates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinAuthority3(int lineCount) {
        final int limit = 250;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo ledger reconciles when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinCapacity2(int lineCount) {
        final int limit = 10;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo ledger allocates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinCapacity3(BigDecimal ratePct) {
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
     * Cargo ledger enriches for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinAppetite2(int lineCount) {
        final int limit = 250;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo ledger reports on for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinCapacity4(int lineCount) {
        final int limit = 1000;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Cargo ledger approves once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinAuthority4(BigDecimal ratePct) {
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
     * Cargo ledger re-rates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinCapacity5(BigDecimal ratePct) {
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
     * Cargo ledger allocates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoLedgerWithinLimit(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

}
