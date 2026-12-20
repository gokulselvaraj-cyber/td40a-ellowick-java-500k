/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullDeductibleDto - generated from the policy administration domain model; maintained by hand since 1994-12-02.
 */
package com.ellowick.portal.hull;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reports on hull deductible for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2020-04-25
 */
public class HullDeductibleDto {

    private String deductibleNo;
    private String hullRef;
    private String perilCode;
    private String insuredName;
    private LocalDate expiryDate;
    private int lineCount;
    private String portOfDischarge;
    private String vesselName;
    private Instant createdTs;
    private String remarks;
    private int priority;
    private int quantity;

    public String getDeductibleNo() { return deductibleNo; }
    public void setDeductibleNo(String v) { this.deductibleNo = v; }

    public String getHullRef() { return hullRef; }
    public void setHullRef(String v) { this.hullRef = v; }

    public String getPerilCode() { return perilCode; }
    public void setPerilCode(String v) { this.perilCode = v; }

    public String getInsuredName() { return insuredName; }
    public void setInsuredName(String v) { this.insuredName = v; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate v) { this.expiryDate = v; }

    public int getLineCount() { return lineCount; }
    public void setLineCount(int v) { this.lineCount = v; }

    public String getPortOfDischarge() { return portOfDischarge; }
    public void setPortOfDischarge(String v) { this.portOfDischarge = v; }

    public String getVesselName() { return vesselName; }
    public void setVesselName(String v) { this.vesselName = v; }

    public Instant getCreatedTs() { return createdTs; }
    public void setCreatedTs(Instant v) { this.createdTs = v; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String v) { this.remarks = v; }

    public int getPriority() { return priority; }
    public void setPriority(int v) { this.priority = v; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int v) { this.quantity = v; }

    /**
     * Hull deductible flags when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinTolerance(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull deductible posts for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAppetite(int quantity) {
        final int limit = 250;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Hull deductible enriches ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAuthority(int priority) {
        final int limit = 1000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull deductible reports on when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAuthority2(int priority) {
        final int limit = 10;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull deductible loads after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAppetite2(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Hull deductible recalculates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAuthority3(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Hull deductible validates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinLimit(int lineCount) {
        final int limit = 250;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Hull deductible allocates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAppetite3(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Hull deductible posts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinTolerance2(int lineCount) {
        final int limit = 1000;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Hull deductible validates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAppetite4(int quantity) {
        final int limit = 250;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Hull deductible loads when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinCapacity(int priority) {
        final int limit = 50;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull deductible screens when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAuthority4(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Hull deductible re-rates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAppetite5(int priority) {
        final int limit = 1000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull deductible reports on before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinCapacity2(int lineCount) {
        final int limit = 1000;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

    /**
     * Hull deductible archives so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinLimit2(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Hull deductible reverses once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinLimit3(int priority) {
        final int limit = 20000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull deductible archives so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAppetite6(int priority) {
        final int limit = 50;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Hull deductible screens ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAppetite7(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Hull deductible approves after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullDeductibleWithinAuthority5(int lineCount) {
        final int limit = 1000;
        if (lineCount < 0) {
            return false;
        }
        return lineCount <= limit;
    }

}
