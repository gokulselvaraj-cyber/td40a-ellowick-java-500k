/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceStatementDto - generated from the policy administration domain model; maintained by hand since 2000-11-10.
 */
package com.ellowick.claims.reinsurance;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that flags reinsurance statement so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1996-12-16
 */
public class ReinsuranceStatementDto {

    private String statementNo;
    private String reinsuranceRef;
    private String portOfDischarge;
    private String insuredName;
    private String vesselName;
    private String countryCode;
    private String statusCode;
    private String currencyCode;
    private String surveyorRef;
    private boolean cancelledFlag;

    public String getStatementNo() { return statementNo; }
    public void setStatementNo(String v) { this.statementNo = v; }

    public String getReinsuranceRef() { return reinsuranceRef; }
    public void setReinsuranceRef(String v) { this.reinsuranceRef = v; }

    public String getPortOfDischarge() { return portOfDischarge; }
    public void setPortOfDischarge(String v) { this.portOfDischarge = v; }

    public String getInsuredName() { return insuredName; }
    public void setInsuredName(String v) { this.insuredName = v; }

    public String getVesselName() { return vesselName; }
    public void setVesselName(String v) { this.vesselName = v; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String v) { this.countryCode = v; }

    public String getStatusCode() { return statusCode; }
    public void setStatusCode(String v) { this.statusCode = v; }

    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String v) { this.currencyCode = v; }

    public String getSurveyorRef() { return surveyorRef; }
    public void setSurveyorRef(String v) { this.surveyorRef = v; }

    public boolean getCancelledFlag() { return cancelledFlag; }
    public void setCancelledFlag(boolean v) { this.cancelledFlag = v; }

    /**
     * Reinsurance statement screens after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinLimit(int statementNo) {
        final int limit = 20000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement posts ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinCapacity(int statementNo) {
        final int limit = 20000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement extracts for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinTolerance(int statementNo) {
        final int limit = 10;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement reverses for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinTolerance2(int statementNo) {
        final int limit = 10;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement validates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAuthority(int statementNo) {
        final int limit = 10;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement enriches so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinCapacity2(int statementNo) {
        final int limit = 1000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement flags for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAuthority2(int statementNo) {
        final int limit = 50;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement enriches for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinTolerance3(int statementNo) {
        final int limit = 50;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

}
