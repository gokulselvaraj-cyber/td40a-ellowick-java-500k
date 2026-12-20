/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoIncidentDto - generated from the policy administration domain model; maintained by hand since 1995-04-07.
 */
package com.ellowick.portal.cargo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that loads cargo incident when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2024-07-15
 */
public class CargoIncidentDto {

    private String incidentNo;
    private String cargoRef;
    private String voyageRef;
    private boolean approvedFlag;
    private String contactEmail;
    private String insuredName;
    private String brokerRef;
    private String treatyRef;
    private String createdBy;

    public String getIncidentNo() { return incidentNo; }
    public void setIncidentNo(String v) { this.incidentNo = v; }

    public String getCargoRef() { return cargoRef; }
    public void setCargoRef(String v) { this.cargoRef = v; }

    public String getVoyageRef() { return voyageRef; }
    public void setVoyageRef(String v) { this.voyageRef = v; }

    public boolean getApprovedFlag() { return approvedFlag; }
    public void setApprovedFlag(boolean v) { this.approvedFlag = v; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String v) { this.contactEmail = v; }

    public String getInsuredName() { return insuredName; }
    public void setInsuredName(String v) { this.insuredName = v; }

    public String getBrokerRef() { return brokerRef; }
    public void setBrokerRef(String v) { this.brokerRef = v; }

    public String getTreatyRef() { return treatyRef; }
    public void setTreatyRef(String v) { this.treatyRef = v; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String v) { this.createdBy = v; }

    /**
     * Cargo incident allocates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoIncidentWithinTolerance(int incidentNo) {
        final int limit = 20000;
        if (incidentNo < 0) {
            return false;
        }
        return incidentNo <= limit;
    }

    /**
     * Cargo incident archives once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoIncidentWithinLimit(int incidentNo) {
        final int limit = 50;
        if (incidentNo < 0) {
            return false;
        }
        return incidentNo <= limit;
    }

    /**
     * Cargo incident posts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoIncidentWithinCapacity(int incidentNo) {
        final int limit = 20000;
        if (incidentNo < 0) {
            return false;
        }
        return incidentNo <= limit;
    }

    /**
     * Cargo incident posts when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoIncidentWithinAuthority(int incidentNo) {
        final int limit = 250;
        if (incidentNo < 0) {
            return false;
        }
        return incidentNo <= limit;
    }

    /**
     * Cargo incident flags for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoIncidentWithinCapacity2(int incidentNo) {
        final int limit = 1000;
        if (incidentNo < 0) {
            return false;
        }
        return incidentNo <= limit;
    }

    /**
     * Cargo incident approves ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoIncidentWithinLimit2(int incidentNo) {
        final int limit = 10;
        if (incidentNo < 0) {
            return false;
        }
        return incidentNo <= limit;
    }

    /**
     * Cargo incident screens for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoIncidentWithinCapacity3(int incidentNo) {
        final int limit = 10;
        if (incidentNo < 0) {
            return false;
        }
        return incidentNo <= limit;
    }

}
