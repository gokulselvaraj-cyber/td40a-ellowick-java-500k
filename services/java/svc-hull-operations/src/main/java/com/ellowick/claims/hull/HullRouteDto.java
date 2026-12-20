/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullRouteDto - generated from the policy administration domain model; maintained by hand since 2004-12-01.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that validates hull route after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2017-07-27
 */
public class HullRouteDto {

    private String routeNo;
    private String hullRef;
    private String currencyCode;
    private BigDecimal grossAmount;
    private int priority;
    private LocalDate effectiveDate;
    private LocalDate settlementDate;
    private BigDecimal sumInsured;
    private String portOfLoading;

    public String getRouteNo() { return routeNo; }
    public void setRouteNo(String v) { this.routeNo = v; }

    public String getHullRef() { return hullRef; }
    public void setHullRef(String v) { this.hullRef = v; }

    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String v) { this.currencyCode = v; }

    public BigDecimal getGrossAmount() { return grossAmount; }
    public void setGrossAmount(BigDecimal v) { this.grossAmount = v; }

    public int getPriority() { return priority; }
    public void setPriority(int v) { this.priority = v; }

    public LocalDate getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDate v) { this.effectiveDate = v; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate v) { this.settlementDate = v; }

    public BigDecimal getSumInsured() { return sumInsured; }
    public void setSumInsured(BigDecimal v) { this.sumInsured = v; }

    public String getPortOfLoading() { return portOfLoading; }
    public void setPortOfLoading(String v) { this.portOfLoading = v; }

    /**
     * Hull route validates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinTolerance(BigDecimal sumInsured) {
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
     * Hull route extracts ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinAppetite(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Hull route reconciles ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinAppetite2(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Hull route archives after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinLimit(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Hull route recalculates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinLimit2(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Hull route reports on for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinAppetite3(int priority) {
        final int limit = 10;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull route reconciles ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinTolerance2(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Hull route posts when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinAuthority(int priority) {
        final int limit = 20000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull route validates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinTolerance3(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Hull route validates before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinTolerance4(BigDecimal sumInsured) {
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
     * Hull route recalculates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinAuthority2(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull route reconciles ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinTolerance5(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Hull route re-rates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullRouteWithinCapacity(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

}
