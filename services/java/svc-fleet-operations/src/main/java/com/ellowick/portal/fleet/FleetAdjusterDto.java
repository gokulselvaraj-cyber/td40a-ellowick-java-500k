/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetAdjusterDto - generated from the policy administration domain model; maintained by hand since 2008-03-25.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that validates fleet adjuster so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2017-07-06
 */
public class FleetAdjusterDto {

    private String adjusterNo;
    private String fleetRef;
    private boolean lienFlag;
    private BigDecimal grossAmount;
    private BigDecimal reserveAmount;
    private String treatyRef;
    private String contactEmail;
    private Instant createdTs;
    private String voyageRef;
    private String surveyorRef;
    private boolean approvedFlag;
    private BigDecimal deductibleAmount;

    public String getAdjusterNo() { return adjusterNo; }
    public void setAdjusterNo(String v) { this.adjusterNo = v; }

    public String getFleetRef() { return fleetRef; }
    public void setFleetRef(String v) { this.fleetRef = v; }

    public boolean getLienFlag() { return lienFlag; }
    public void setLienFlag(boolean v) { this.lienFlag = v; }

    public BigDecimal getGrossAmount() { return grossAmount; }
    public void setGrossAmount(BigDecimal v) { this.grossAmount = v; }

    public BigDecimal getReserveAmount() { return reserveAmount; }
    public void setReserveAmount(BigDecimal v) { this.reserveAmount = v; }

    public String getTreatyRef() { return treatyRef; }
    public void setTreatyRef(String v) { this.treatyRef = v; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String v) { this.contactEmail = v; }

    public Instant getCreatedTs() { return createdTs; }
    public void setCreatedTs(Instant v) { this.createdTs = v; }

    public String getVoyageRef() { return voyageRef; }
    public void setVoyageRef(String v) { this.voyageRef = v; }

    public String getSurveyorRef() { return surveyorRef; }
    public void setSurveyorRef(String v) { this.surveyorRef = v; }

    public boolean getApprovedFlag() { return approvedFlag; }
    public void setApprovedFlag(boolean v) { this.approvedFlag = v; }

    public BigDecimal getDeductibleAmount() { return deductibleAmount; }
    public void setDeductibleAmount(BigDecimal v) { this.deductibleAmount = v; }

    /**
     * Fleet adjuster reconciles so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetAdjusterWithinTolerance(BigDecimal deductibleAmount) {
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
     * Fleet adjuster validates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetAdjusterWithinCapacity(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Fleet adjuster recalculates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetAdjusterWithinTolerance2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Fleet adjuster archives for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetAdjusterWithinLimit(BigDecimal reserveAmount) {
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
     * Fleet adjuster approves when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetAdjusterWithinAuthority(BigDecimal deductibleAmount) {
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
     * Fleet adjuster extracts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetAdjusterWithinLimit2(BigDecimal grossAmount) {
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
     * Fleet adjuster reconciles for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetAdjusterWithinCapacity2(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

}
