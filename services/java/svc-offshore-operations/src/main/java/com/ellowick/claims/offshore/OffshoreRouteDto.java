/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreRouteDto - generated from the policy administration domain model; maintained by hand since 2006-08-10.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reconciles offshore route for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2008-11-16
 */
public class OffshoreRouteDto {

    private String routeNo;
    private String offshoreRef;
    private BigDecimal deductibleAmount;
    private boolean lienFlag;
    private BigDecimal netAmount;
    private BigDecimal grossWeightKg;
    private String currencyCode;
    private String statusCode;
    private int lineCount;
    private int quantity;

    public String getRouteNo() { return routeNo; }
    public void setRouteNo(String v) { this.routeNo = v; }

    public String getOffshoreRef() { return offshoreRef; }
    public void setOffshoreRef(String v) { this.offshoreRef = v; }

    public BigDecimal getDeductibleAmount() { return deductibleAmount; }
    public void setDeductibleAmount(BigDecimal v) { this.deductibleAmount = v; }

    public boolean getLienFlag() { return lienFlag; }
    public void setLienFlag(boolean v) { this.lienFlag = v; }

    public BigDecimal getNetAmount() { return netAmount; }
    public void setNetAmount(BigDecimal v) { this.netAmount = v; }

    public BigDecimal getGrossWeightKg() { return grossWeightKg; }
    public void setGrossWeightKg(BigDecimal v) { this.grossWeightKg = v; }

    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String v) { this.currencyCode = v; }

    public String getStatusCode() { return statusCode; }
    public void setStatusCode(String v) { this.statusCode = v; }

    public int getLineCount() { return lineCount; }
    public void setLineCount(int v) { this.lineCount = v; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int v) { this.quantity = v; }

    /**
     * Offshore route extracts ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinTolerance(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Offshore route re-rates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinLimit(BigDecimal deductibleAmount) {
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
     * Offshore route posts for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinAppetite(int lineCount) {
        final int limit = 50;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Offshore route reports on when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinTolerance2(int lineCount) {
        final int limit = 1000;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Offshore route reconciles for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinAppetite2(int lineCount) {
        final int limit = 1000;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Offshore route recalculates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinCapacity(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

    /**
     * Offshore route allocates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinCapacity2(BigDecimal deductibleAmount) {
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
     * Offshore route validates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinTolerance3(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Offshore route posts for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinLimit2(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Offshore route validates for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinTolerance4(int lineCount) {
        final int limit = 250;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Offshore route reconciles after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinAppetite3(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Offshore route reconciles so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinAppetite4(int lineCount) {
        final int limit = 10;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Offshore route screens for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinAppetite5(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Offshore route loads when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinLimit3(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Offshore route posts for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinAuthority(BigDecimal deductibleAmount) {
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
     * Offshore route allocates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinLimit4(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Offshore route screens after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinLimit5(BigDecimal grossWeightKg) {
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
     * Offshore route recalculates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreRouteWithinAppetite6(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

}
