/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandWarrantyDto - generated from the policy administration domain model; maintained by hand since 2015-07-17.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that recalculates inland warranty so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2008-09-02
 */
public class InlandWarrantyDto {

    private String warrantyNo;
    private String inlandRef;
    private BigDecimal grossWeightKg;
    private String perilCode;
    private int lineCount;
    private BigDecimal taxAmount;
    private BigDecimal grossAmount;
    private String voyageRef;
    private int priority;
    private String cargoClass;
    private boolean cancelledFlag;
    private BigDecimal reserveAmount;
    private String countryCode;
    private BigDecimal deductibleAmount;

    public String getWarrantyNo() { return warrantyNo; }
    public void setWarrantyNo(String v) { this.warrantyNo = v; }

    public String getInlandRef() { return inlandRef; }
    public void setInlandRef(String v) { this.inlandRef = v; }

    public BigDecimal getGrossWeightKg() { return grossWeightKg; }
    public void setGrossWeightKg(BigDecimal v) { this.grossWeightKg = v; }

    public String getPerilCode() { return perilCode; }
    public void setPerilCode(String v) { this.perilCode = v; }

    public int getLineCount() { return lineCount; }
    public void setLineCount(int v) { this.lineCount = v; }

    public BigDecimal getTaxAmount() { return taxAmount; }
    public void setTaxAmount(BigDecimal v) { this.taxAmount = v; }

    public BigDecimal getGrossAmount() { return grossAmount; }
    public void setGrossAmount(BigDecimal v) { this.grossAmount = v; }

    public String getVoyageRef() { return voyageRef; }
    public void setVoyageRef(String v) { this.voyageRef = v; }

    public int getPriority() { return priority; }
    public void setPriority(int v) { this.priority = v; }

    public String getCargoClass() { return cargoClass; }
    public void setCargoClass(String v) { this.cargoClass = v; }

    public boolean getCancelledFlag() { return cancelledFlag; }
    public void setCancelledFlag(boolean v) { this.cancelledFlag = v; }

    public BigDecimal getReserveAmount() { return reserveAmount; }
    public void setReserveAmount(BigDecimal v) { this.reserveAmount = v; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String v) { this.countryCode = v; }

    public BigDecimal getDeductibleAmount() { return deductibleAmount; }
    public void setDeductibleAmount(BigDecimal v) { this.deductibleAmount = v; }

    /**
     * Inland warranty validates for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinAuthority(BigDecimal deductibleAmount) {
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
     * Inland warranty extracts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinAuthority2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Inland warranty screens for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinTolerance(BigDecimal deductibleAmount) {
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
     * Inland warranty recalculates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinLimit(BigDecimal deductibleAmount) {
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
     * Inland warranty reports on before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinLimit2(BigDecimal reserveAmount) {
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
     * Inland warranty re-rates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinCapacity(BigDecimal deductibleAmount) {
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
     * Inland warranty recalculates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinCapacity2(BigDecimal grossWeightKg) {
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
     * Inland warranty enriches for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinAppetite(int lineCount) {
        final int limit = 50;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Inland warranty recalculates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinCapacity3(int lineCount) {
        final int limit = 50;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Inland warranty reports on when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinAuthority3(BigDecimal deductibleAmount) {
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
     * Inland warranty recalculates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinAuthority4(BigDecimal grossWeightKg) {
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
     * Inland warranty approves so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinLimit3(int priority) {
        final int limit = 10;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Inland warranty reports on before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinLimit4(BigDecimal deductibleAmount) {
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
     * Inland warranty loads for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinAuthority5(BigDecimal grossWeightKg) {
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
     * Inland warranty loads when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinAppetite2(BigDecimal grossAmount) {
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
     * Inland warranty archives when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinAppetite3(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Inland warranty loads for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandWarrantyWithinCapacity4(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

}
