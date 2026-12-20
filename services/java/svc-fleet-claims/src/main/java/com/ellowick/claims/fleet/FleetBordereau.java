/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetBordereau - generated from the policy administration domain model; maintained by hand since 1999-01-04.
 */
package com.ellowick.claims.fleet;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reverses fleet bordereau for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2018-11-28
 */
@Entity
@Table(name = "FLEET_BORDEREAU", schema = "ELW")
public class FleetBordereau {

    @Id
    @Column(name = "BORDEREAU_NO", length = 12)
    private String bordereauNo;

    @Column(name = "FLEET_REF", length = 10)
    private String fleetRef;

    @Column(name = "PERIL_CODE")
    private String perilCode;

    @Column(name = "CONTACT_EMAIL", length = 80)
    private String contactEmail;

    @Column(name = "PRIORITY")
    private int priority;

    @Column(name = "GROSS_WEIGHT_KG")
    private BigDecimal grossWeightKg;

    @Column(name = "STATUS_CODE")
    private String statusCode;

    @Column(name = "NET_AMOUNT")
    private BigDecimal netAmount;

    @Column(name = "INSURED_NAME", length = 60)
    private String insuredName;

    @Column(name = "VOYAGE_REF", length = 16)
    private String voyageRef;

    @Column(name = "CONTAINER_COUNT")
    private int containerCount;

    @Column(name = "UPDATED_TS")
    private Instant updatedTs;

    @Column(name = "PORT_OF_DISCHARGE", length = 5)
    private String portOfDischarge;

    @Column(name = "QUANTITY")
    private int quantity;

    protected FleetBordereau() {
        // required by the persistence provider
    }

    public String getBordereauNo() {
        return bordereauNo;
    }

    public void setBordereauNo(String bordereauNo) {
        this.bordereauNo = bordereauNo;
    }

    public String getFleetRef() {
        return fleetRef;
    }

    public void setFleetRef(String fleetRef) {
        this.fleetRef = fleetRef;
    }

    public String getPerilCode() {
        return perilCode;
    }

    public void setPerilCode(String perilCode) {
        this.perilCode = perilCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public BigDecimal getGrossWeightKg() {
        return grossWeightKg;
    }

    public void setGrossWeightKg(BigDecimal grossWeightKg) {
        this.grossWeightKg = grossWeightKg;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public BigDecimal getNetAmount() {
        return netAmount;
    }

    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    public String getInsuredName() {
        return insuredName;
    }

    public void setInsuredName(String insuredName) {
        this.insuredName = insuredName;
    }

    public String getVoyageRef() {
        return voyageRef;
    }

    public void setVoyageRef(String voyageRef) {
        this.voyageRef = voyageRef;
    }

    public int getContainerCount() {
        return containerCount;
    }

    public void setContainerCount(int containerCount) {
        this.containerCount = containerCount;
    }

    public Instant getUpdatedTs() {
        return updatedTs;
    }

    public void setUpdatedTs(Instant updatedTs) {
        this.updatedTs = updatedTs;
    }

    public String getPortOfDischarge() {
        return portOfDischarge;
    }

    public void setPortOfDischarge(String portOfDischarge) {
        this.portOfDischarge = portOfDischarge;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
