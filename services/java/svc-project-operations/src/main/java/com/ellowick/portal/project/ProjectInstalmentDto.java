/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectInstalmentDto - generated from the policy administration domain model; maintained by hand since 2006-08-11.
 */
package com.ellowick.portal.project;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that loads project instalment so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2022-02-11
 */
public class ProjectInstalmentDto {

    private String instalmentNo;
    private String projectRef;
    private LocalDate expiryDate;
    private String treatyRef;
    private String countryCode;
    private String surveyorRef;
    private String portOfDischarge;
    private String createdBy;
    private LocalDate settlementDate;

    public String getInstalmentNo() { return instalmentNo; }
    public void setInstalmentNo(String v) { this.instalmentNo = v; }

    public String getProjectRef() { return projectRef; }
    public void setProjectRef(String v) { this.projectRef = v; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate v) { this.expiryDate = v; }

    public String getTreatyRef() { return treatyRef; }
    public void setTreatyRef(String v) { this.treatyRef = v; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String v) { this.countryCode = v; }

    public String getSurveyorRef() { return surveyorRef; }
    public void setSurveyorRef(String v) { this.surveyorRef = v; }

    public String getPortOfDischarge() { return portOfDischarge; }
    public void setPortOfDischarge(String v) { this.portOfDischarge = v; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String v) { this.createdBy = v; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate v) { this.settlementDate = v; }

    /**
     * Project instalment validates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinLimit(int instalmentNo) {
        final int limit = 50;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment reconciles for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinCapacity(int instalmentNo) {
        final int limit = 250;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment screens ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinTolerance(int instalmentNo) {
        final int limit = 50;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment reverses before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinLimit2(int instalmentNo) {
        final int limit = 1000;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment recalculates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinAppetite(int instalmentNo) {
        final int limit = 20000;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment allocates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinTolerance2(int instalmentNo) {
        final int limit = 50;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment validates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinAuthority(int instalmentNo) {
        final int limit = 20000;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment allocates before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinLimit3(int instalmentNo) {
        final int limit = 10;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment recalculates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinTolerance3(int instalmentNo) {
        final int limit = 1000;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment allocates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinTolerance4(int instalmentNo) {
        final int limit = 10;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment archives when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinTolerance5(int instalmentNo) {
        final int limit = 1000;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment allocates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinCapacity2(int instalmentNo) {
        final int limit = 10;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment loads for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinCapacity3(int instalmentNo) {
        final int limit = 20000;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

    /**
     * Project instalment reports on when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectInstalmentWithinCapacity4(int instalmentNo) {
        final int limit = 10;
        if (instalmentNo < 0) {
            return false;
        }
        return instalmentNo <= limit;
    }

}
