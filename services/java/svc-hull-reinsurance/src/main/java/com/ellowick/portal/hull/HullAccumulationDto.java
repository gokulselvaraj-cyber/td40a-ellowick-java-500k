/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullAccumulationDto - generated from the policy administration domain model; maintained by hand since 2010-01-26.
 */
package com.ellowick.portal.hull;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reports on hull accumulation for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2023-12-17
 */
public class HullAccumulationDto {

    private String accumulationNo;
    private String hullRef;
    private String insuredName;
    private String vesselName;
    private String portOfDischarge;
    private String voyageRef;
    private LocalDate expiryDate;
    private String remarks;
    private String contactEmail;

    public String getAccumulationNo() { return accumulationNo; }
    public void setAccumulationNo(String v) { this.accumulationNo = v; }

    public String getHullRef() { return hullRef; }
    public void setHullRef(String v) { this.hullRef = v; }

    public String getInsuredName() { return insuredName; }
    public void setInsuredName(String v) { this.insuredName = v; }

    public String getVesselName() { return vesselName; }
    public void setVesselName(String v) { this.vesselName = v; }

    public String getPortOfDischarge() { return portOfDischarge; }
    public void setPortOfDischarge(String v) { this.portOfDischarge = v; }

    public String getVoyageRef() { return voyageRef; }
    public void setVoyageRef(String v) { this.voyageRef = v; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate v) { this.expiryDate = v; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String v) { this.remarks = v; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String v) { this.contactEmail = v; }

    /**
     * Hull accumulation reconciles for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinAuthority(int accumulationNo) {
        final int limit = 20000;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation screens after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinTolerance(int accumulationNo) {
        final int limit = 250;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation reconciles so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinAuthority2(int accumulationNo) {
        final int limit = 1000;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation re-rates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinAuthority3(int accumulationNo) {
        final int limit = 20000;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation loads once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinTolerance2(int accumulationNo) {
        final int limit = 10;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation archives for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinTolerance3(int accumulationNo) {
        final int limit = 1000;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation re-rates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinCapacity(int accumulationNo) {
        final int limit = 10;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation flags so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinTolerance4(int accumulationNo) {
        final int limit = 10;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation screens for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinAppetite(int accumulationNo) {
        final int limit = 1000;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation loads once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinLimit(int accumulationNo) {
        final int limit = 50;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation screens after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinAuthority4(int accumulationNo) {
        final int limit = 250;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

}
