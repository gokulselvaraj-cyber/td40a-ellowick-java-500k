/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreClaim - generated from the policy administration domain model; maintained by hand since 2016-02-02.
 */
package com.ellowick.portal.offshore;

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
 * Component that reports on offshore claim once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2005-07-26
 */
@Entity
@Table(name = "OFFSHORE_CLAIM", schema = "ELW")
public class OffshoreClaim {

    @Id
    @Column(name = "CLAIM_NO", length = 12)
    private String claimNo;

    @Column(name = "OFFSHORE_REF", length = 10)
    private String offshoreRef;

    @Column(name = "VESSEL_NAME", length = 40)
    private String vesselName;

    @Column(name = "STATUS_CODE")
    private String statusCode;

    @Column(name = "SURVEYOR_REF", length = 12)
    private String surveyorRef;

    @Column(name = "PRIORITY")
    private int priority;

    @Column(name = "GROSS_AMOUNT")
    private BigDecimal grossAmount;

    @Column(name = "QUANTITY")
    private int quantity;

    @Column(name = "LINE_COUNT")
    private int lineCount;

    @Column(name = "UPDATED_TS")
    private Instant updatedTs;

    @Column(name = "PERIL_CODE")
    private String perilCode;

    @Column(name = "RATE_PCT")
    private BigDecimal ratePct;

    protected OffshoreClaim() {
        // required by the persistence provider
    }

    public String getClaimNo() {
        return claimNo;
    }

    public void setClaimNo(String claimNo) {
        this.claimNo = claimNo;
    }

    public String getOffshoreRef() {
        return offshoreRef;
    }

    public void setOffshoreRef(String offshoreRef) {
        this.offshoreRef = offshoreRef;
    }

    public String getVesselName() {
        return vesselName;
    }

    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getSurveyorRef() {
        return surveyorRef;
    }

    public void setSurveyorRef(String surveyorRef) {
        this.surveyorRef = surveyorRef;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public BigDecimal getGrossAmount() {
        return grossAmount;
    }

    public void setGrossAmount(BigDecimal grossAmount) {
        this.grossAmount = grossAmount;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getLineCount() {
        return lineCount;
    }

    public void setLineCount(int lineCount) {
        this.lineCount = lineCount;
    }

    public Instant getUpdatedTs() {
        return updatedTs;
    }

    public void setUpdatedTs(Instant updatedTs) {
        this.updatedTs = updatedTs;
    }

    public String getPerilCode() {
        return perilCode;
    }

    public void setPerilCode(String perilCode) {
        this.perilCode = perilCode;
    }

    public BigDecimal getRatePct() {
        return ratePct;
    }

    public void setRatePct(BigDecimal ratePct) {
        this.ratePct = ratePct;
    }

}
