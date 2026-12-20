/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StoragePeril - generated from the policy administration domain model; maintained by hand since 2023-10-18.
 */
package com.ellowick.portal.storage;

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
 * Component that archives storage peril when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2024-04-03
 */
@Entity
@Table(name = "STORAGE_PERIL", schema = "ELW")
public class StoragePeril {

    @Id
    @Column(name = "PERIL_NO", length = 12)
    private String perilNo;

    @Column(name = "STORAGE_REF", length = 12)
    private String storageRef;

    @Column(name = "NET_AMOUNT")
    private BigDecimal netAmount;

    @Column(name = "TAX_AMOUNT")
    private BigDecimal taxAmount;

    @Column(name = "QUANTITY")
    private int quantity;

    @Column(name = "LINE_COUNT")
    private int lineCount;

    @Column(name = "UPDATED_TS")
    private Instant updatedTs;

    @Column(name = "REMARKS", length = 120)
    private String remarks;

    @Column(name = "TREATY_REF", length = 12)
    private String treatyRef;

    @Column(name = "STATUS_CODE")
    private String statusCode;

    @Column(name = "SETTLEMENT_DATE")
    private LocalDate settlementDate;

    protected StoragePeril() {
        // required by the persistence provider
    }

    public String getPerilNo() {
        return perilNo;
    }

    public void setPerilNo(String perilNo) {
        this.perilNo = perilNo;
    }

    public String getStorageRef() {
        return storageRef;
    }

    public void setStorageRef(String storageRef) {
        this.storageRef = storageRef;
    }

    public BigDecimal getNetAmount() {
        return netAmount;
    }

    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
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

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getTreatyRef() {
        return treatyRef;
    }

    public void setTreatyRef(String treatyRef) {
        this.treatyRef = treatyRef;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

}
