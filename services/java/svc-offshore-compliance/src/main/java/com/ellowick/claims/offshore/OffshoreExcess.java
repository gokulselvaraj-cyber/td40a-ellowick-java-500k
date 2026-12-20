/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreExcess - generated from the policy administration domain model; maintained by hand since 1995-10-26.
 */
package com.ellowick.claims.offshore;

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
 * Component that enriches offshore excess for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2015-02-20
 */
@Entity
@Table(name = "OFFSHORE_EXCESS", schema = "ELW")
public class OffshoreExcess {

    @Id
    @Column(name = "EXCESS_NO", length = 12)
    private String excessNo;

    @Column(name = "OFFSHORE_REF", length = 10)
    private String offshoreRef;

    @Column(name = "VOYAGE_REF", length = 16)
    private String voyageRef;

    @Column(name = "CURRENCY_CODE")
    private String currencyCode;

    @Column(name = "CONTAINER_COUNT")
    private int containerCount;

    @Column(name = "SETTLEMENT_DATE")
    private LocalDate settlementDate;

    @Column(name = "SUM_INSURED")
    private BigDecimal sumInsured;

    @Column(name = "VESSEL_NAME", length = 40)
    private String vesselName;

    @Column(name = "EFFECTIVE_DATE")
    private LocalDate effectiveDate;

    @Column(name = "LINE_COUNT")
    private int lineCount;

    protected OffshoreExcess() {
        // required by the persistence provider
    }

    public String getExcessNo() {
        return excessNo;
    }

    public void setExcessNo(String excessNo) {
        this.excessNo = excessNo;
    }

    public String getOffshoreRef() {
        return offshoreRef;
    }

    public void setOffshoreRef(String offshoreRef) {
        this.offshoreRef = offshoreRef;
    }

    public String getVoyageRef() {
        return voyageRef;
    }

    public void setVoyageRef(String voyageRef) {
        this.voyageRef = voyageRef;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public int getContainerCount() {
        return containerCount;
    }

    public void setContainerCount(int containerCount) {
        this.containerCount = containerCount;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    public BigDecimal getSumInsured() {
        return sumInsured;
    }

    public void setSumInsured(BigDecimal sumInsured) {
        this.sumInsured = sumInsured;
    }

    public String getVesselName() {
        return vesselName;
    }

    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public int getLineCount() {
        return lineCount;
    }

    public void setLineCount(int lineCount) {
        this.lineCount = lineCount;
    }

}
