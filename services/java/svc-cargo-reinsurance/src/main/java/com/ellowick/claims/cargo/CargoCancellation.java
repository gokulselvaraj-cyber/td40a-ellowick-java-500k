/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCancellation - generated from the policy administration domain model; maintained by hand since 2009-07-28.
 */
package com.ellowick.claims.cargo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that enriches cargo cancellation so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2019-11-23
 */
@Entity
@Table(name = "CARGO_CANCELLATION", schema = "ELW")
public class CargoCancellation {

    @Id
    @Column(name = "CANCELLATION_NO", length = 12)
    private String cancellationNo;

    @Column(name = "CARGO_REF", length = 12)
    private String cargoRef;

    @Column(name = "SURVEYOR_REF", length = 12)
    private String surveyorRef;

    @Column(name = "GROSS_AMOUNT")
    private BigDecimal grossAmount;

    @Column(name = "COUNTRY_CODE")
    private String countryCode;

    @Column(name = "PRIORITY")
    private int priority;

    @Column(name = "EXPIRY_DATE")
    private LocalDate expiryDate;

    @Column(name = "RATE_PCT")
    private BigDecimal ratePct;

    @Column(name = "QUANTITY")
    private int quantity;

    @Column(name = "APPROVED_FLAG")
    private boolean approvedFlag;

    protected CargoCancellation() {
        // required by the persistence provider
    }

    public String getCancellationNo() {
        return cancellationNo;
    }

    public void setCancellationNo(String cancellationNo) {
        this.cancellationNo = cancellationNo;
    }

    public String getCargoRef() {
        return cargoRef;
    }

    public void setCargoRef(String cargoRef) {
        this.cargoRef = cargoRef;
    }

    public String getSurveyorRef() {
        return surveyorRef;
    }

    public void setSurveyorRef(String surveyorRef) {
        this.surveyorRef = surveyorRef;
    }

    public BigDecimal getGrossAmount() {
        return grossAmount;
    }

    public void setGrossAmount(BigDecimal grossAmount) {
        this.grossAmount = grossAmount;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public BigDecimal getRatePct() {
        return ratePct;
    }

    public void setRatePct(BigDecimal ratePct) {
        this.ratePct = ratePct;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean getApprovedFlag() {
        return approvedFlag;
    }

    public void setApprovedFlag(boolean approvedFlag) {
        this.approvedFlag = approvedFlag;
    }

    /**
     * Cargo cancellation screens after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCancellationWithinAuthority(int priority) {
        final int limit = 1000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Cargo cancellation archives so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCancellationWithinTolerance(int priority) {
        final int limit = 10;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

}
