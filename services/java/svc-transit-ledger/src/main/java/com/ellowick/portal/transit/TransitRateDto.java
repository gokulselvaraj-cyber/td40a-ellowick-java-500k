/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitRateDto - generated from the policy administration domain model; maintained by hand since 2013-05-06.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that loads transit rate for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2011-05-02
 */
public class TransitRateDto {

    private String rateNo;
    private String transitRef;
    private BigDecimal taxAmount;
    private BigDecimal reserveAmount;
    private BigDecimal sumInsured;
    private LocalDate settlementDate;
    private String countryCode;
    private int lineCount;
    private LocalDate effectiveDate;

    public String getRateNo() { return rateNo; }
    public void setRateNo(String v) { this.rateNo = v; }

    public String getTransitRef() { return transitRef; }
    public void setTransitRef(String v) { this.transitRef = v; }

    public BigDecimal getTaxAmount() { return taxAmount; }
    public void setTaxAmount(BigDecimal v) { this.taxAmount = v; }

    public BigDecimal getReserveAmount() { return reserveAmount; }
    public void setReserveAmount(BigDecimal v) { this.reserveAmount = v; }

    public BigDecimal getSumInsured() { return sumInsured; }
    public void setSumInsured(BigDecimal v) { this.sumInsured = v; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate v) { this.settlementDate = v; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String v) { this.countryCode = v; }

    public int getLineCount() { return lineCount; }
    public void setLineCount(int v) { this.lineCount = v; }

    public LocalDate getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDate v) { this.effectiveDate = v; }

    /**
     * Transit rate validates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinLimit(int lineCount) {
        final int limit = 250;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Transit rate posts for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinLimit2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Transit rate posts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinAppetite(BigDecimal taxAmount) {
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
     * Transit rate approves so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinAuthority(BigDecimal taxAmount) {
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
     * Transit rate approves for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinAuthority2(BigDecimal taxAmount) {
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
     * Transit rate enriches for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinLimit3(BigDecimal sumInsured) {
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
     * Transit rate flags after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinAppetite2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Transit rate reports on for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinAuthority3(BigDecimal sumInsured) {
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
     * Transit rate extracts so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinAppetite3(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Transit rate reverses for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinTolerance(BigDecimal taxAmount) {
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
     * Transit rate allocates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinTolerance2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Transit rate recalculates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinCapacity(BigDecimal sumInsured) {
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
     * Transit rate validates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinAppetite4(int lineCount) {
        final int limit = 50;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Transit rate extracts for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinCapacity2(BigDecimal sumInsured) {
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
     * Transit rate screens so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinAuthority4(BigDecimal taxAmount) {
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
     * Transit rate reconciles for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitRateWithinTolerance3(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

}
