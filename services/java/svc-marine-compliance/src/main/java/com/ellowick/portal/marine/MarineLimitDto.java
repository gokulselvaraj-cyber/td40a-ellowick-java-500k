/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineLimitDto - generated from the policy administration domain model; maintained by hand since 2011-08-23.
 */
package com.ellowick.portal.marine;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reconciles marine limit for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2013-03-08
 */
public class MarineLimitDto {

    private String limitNo;
    private String marineRef;
    private String portOfLoading;
    private String brokerRef;
    private String treatyRef;
    private String remarks;
    private String countryCode;
    private boolean cancelledFlag;
    private Instant updatedTs;
    private String insuredName;
    private String vesselName;
    private LocalDate effectiveDate;

    public String getLimitNo() { return limitNo; }
    public void setLimitNo(String v) { this.limitNo = v; }

    public String getMarineRef() { return marineRef; }
    public void setMarineRef(String v) { this.marineRef = v; }

    public String getPortOfLoading() { return portOfLoading; }
    public void setPortOfLoading(String v) { this.portOfLoading = v; }

    public String getBrokerRef() { return brokerRef; }
    public void setBrokerRef(String v) { this.brokerRef = v; }

    public String getTreatyRef() { return treatyRef; }
    public void setTreatyRef(String v) { this.treatyRef = v; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String v) { this.remarks = v; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String v) { this.countryCode = v; }

    public boolean getCancelledFlag() { return cancelledFlag; }
    public void setCancelledFlag(boolean v) { this.cancelledFlag = v; }

    public Instant getUpdatedTs() { return updatedTs; }
    public void setUpdatedTs(Instant v) { this.updatedTs = v; }

    public String getInsuredName() { return insuredName; }
    public void setInsuredName(String v) { this.insuredName = v; }

    public String getVesselName() { return vesselName; }
    public void setVesselName(String v) { this.vesselName = v; }

    public LocalDate getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDate v) { this.effectiveDate = v; }

    /**
     * Marine limit reconciles when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinAppetite(int limitNo) {
        final int limit = 10;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit allocates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinLimit(int limitNo) {
        final int limit = 250;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit loads when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinTolerance(int limitNo) {
        final int limit = 20000;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit approves ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinLimit2(int limitNo) {
        final int limit = 250;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit archives for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinAppetite2(int limitNo) {
        final int limit = 10;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit posts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinAppetite3(int limitNo) {
        final int limit = 10;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit reports on after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinAppetite4(int limitNo) {
        final int limit = 20000;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit loads for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinLimit3(int limitNo) {
        final int limit = 50;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit reconciles for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinAppetite5(int limitNo) {
        final int limit = 10;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

}
