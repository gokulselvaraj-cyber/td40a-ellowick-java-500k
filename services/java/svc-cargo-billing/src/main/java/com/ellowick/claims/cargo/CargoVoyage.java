/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoVoyage - generated from the policy administration domain model; maintained by hand since 2025-10-09.
 */
package com.ellowick.claims.cargo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that validates cargo voyage when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2004-04-18
 */
@Entity
@Table(name = "CARGO_VOYAGE", schema = "ELW")
public class CargoVoyage {

    @Id
    @Column(name = "VOYAGE_NO", length = 12)
    private String voyageNo;

    @Column(name = "CARGO_REF", length = 12)
    private String cargoRef;

    @Column(name = "CREATED_BY", length = 12)
    private String createdBy;

    @Column(name = "APPROVED_FLAG")
    private boolean approvedFlag;

    @Column(name = "SUM_INSURED")
    private BigDecimal sumInsured;

    @Column(name = "LINE_COUNT")
    private int lineCount;

    @Column(name = "CREATED_TS")
    private Instant createdTs;

    @Column(name = "SETTLEMENT_DATE")
    private LocalDate settlementDate;

    @Column(name = "REMARKS", length = 120)
    private String remarks;

    @Column(name = "EFFECTIVE_DATE")
    private LocalDate effectiveDate;

    @Column(name = "CONTAINER_COUNT")
    private int containerCount;

    @Column(name = "PERIL_CODE")
    private String perilCode;

    protected CargoVoyage() {
        // required by the persistence provider
    }

    public String getVoyageNo() {
        return voyageNo;
    }

    public void setVoyageNo(String voyageNo) {
        this.voyageNo = voyageNo;
    }

    public String getCargoRef() {
        return cargoRef;
    }

    public void setCargoRef(String cargoRef) {
        this.cargoRef = cargoRef;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public boolean getApprovedFlag() {
        return approvedFlag;
    }

    public void setApprovedFlag(boolean approvedFlag) {
        this.approvedFlag = approvedFlag;
    }

    public BigDecimal getSumInsured() {
        return sumInsured;
    }

    public void setSumInsured(BigDecimal sumInsured) {
        this.sumInsured = sumInsured;
    }

    public int getLineCount() {
        return lineCount;
    }

    public void setLineCount(int lineCount) {
        this.lineCount = lineCount;
    }

    public Instant getCreatedTs() {
        return createdTs;
    }

    public void setCreatedTs(Instant createdTs) {
        this.createdTs = createdTs;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public int getContainerCount() {
        return containerCount;
    }

    public void setContainerCount(int containerCount) {
        this.containerCount = containerCount;
    }

    public String getPerilCode() {
        return perilCode;
    }

    public void setPerilCode(String perilCode) {
        this.perilCode = perilCode;
    }

}
