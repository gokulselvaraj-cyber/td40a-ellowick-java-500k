/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StoragePolicyDto - generated from the policy administration domain model; maintained by hand since 1997-03-10.
 */
package com.ellowick.claims.storage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that recalculates storage policy for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2023-09-24
 */
public class StoragePolicyDto {

    private String policyNo;
    private String storageRef;
    private LocalDate settlementDate;
    private String vesselName;
    private String statusCode;
    private boolean approvedFlag;
    private String contactEmail;
    private boolean lienFlag;
    private String insuredName;

    public String getPolicyNo() { return policyNo; }
    public void setPolicyNo(String v) { this.policyNo = v; }

    public String getStorageRef() { return storageRef; }
    public void setStorageRef(String v) { this.storageRef = v; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate v) { this.settlementDate = v; }

    public String getVesselName() { return vesselName; }
    public void setVesselName(String v) { this.vesselName = v; }

    public String getStatusCode() { return statusCode; }
    public void setStatusCode(String v) { this.statusCode = v; }

    public boolean getApprovedFlag() { return approvedFlag; }
    public void setApprovedFlag(boolean v) { this.approvedFlag = v; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String v) { this.contactEmail = v; }

    public boolean getLienFlag() { return lienFlag; }
    public void setLienFlag(boolean v) { this.lienFlag = v; }

    public String getInsuredName() { return insuredName; }
    public void setInsuredName(String v) { this.insuredName = v; }

    /**
     * Storage policy flags when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAuthority(int policyNo) {
        final int limit = 20000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy reverses once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAuthority2(int policyNo) {
        final int limit = 20000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy reconciles when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinLimit(int policyNo) {
        final int limit = 1000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy enriches when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAppetite(int policyNo) {
        final int limit = 250;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy re-rates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinCapacity(int policyNo) {
        final int limit = 250;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy reverses for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAppetite2(int policyNo) {
        final int limit = 250;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy loads so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinCapacity2(int policyNo) {
        final int limit = 10;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy re-rates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinLimit2(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy flags for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinTolerance(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy approves after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinLimit3(int policyNo) {
        final int limit = 1000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy re-rates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinTolerance2(int policyNo) {
        final int limit = 10;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy screens when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinCapacity3(int policyNo) {
        final int limit = 250;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy reconciles once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAuthority3(int policyNo) {
        final int limit = 20000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

}
