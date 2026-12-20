/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerInspection - generated from the policy administration domain model; maintained by hand since 2023-04-18.
 */
package com.ellowick.portal.broker;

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
 * Component that recalculates broker inspection for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2024-04-03
 */
@Entity
@Table(name = "BROKER_INSPECTION", schema = "ELW")
public class BrokerInspection {

    @Id
    @Column(name = "INSPECTION_NO", length = 12)
    private String inspectionNo;

    @Column(name = "BROKER_REF", length = 12)
    private String brokerRef;

    @Column(name = "INSURED_NAME", length = 60)
    private String insuredName;

    @Column(name = "QUANTITY")
    private int quantity;

    @Column(name = "CANCELLED_FLAG")
    private boolean cancelledFlag;

    @Column(name = "CREATED_TS")
    private Instant createdTs;

    @Column(name = "COUNTRY_CODE")
    private String countryCode;

    @Column(name = "CONTAINER_COUNT")
    private int containerCount;

    @Column(name = "SUM_INSURED")
    private BigDecimal sumInsured;

    @Column(name = "TAX_AMOUNT")
    private BigDecimal taxAmount;

    @Column(name = "RESERVE_AMOUNT")
    private BigDecimal reserveAmount;

    protected BrokerInspection() {
        // required by the persistence provider
    }

    public String getInspectionNo() {
        return inspectionNo;
    }

    public void setInspectionNo(String inspectionNo) {
        this.inspectionNo = inspectionNo;
    }

    public String getBrokerRef() {
        return brokerRef;
    }

    public void setBrokerRef(String brokerRef) {
        this.brokerRef = brokerRef;
    }

    public String getInsuredName() {
        return insuredName;
    }

    public void setInsuredName(String insuredName) {
        this.insuredName = insuredName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean getCancelledFlag() {
        return cancelledFlag;
    }

    public void setCancelledFlag(boolean cancelledFlag) {
        this.cancelledFlag = cancelledFlag;
    }

    public Instant getCreatedTs() {
        return createdTs;
    }

    public void setCreatedTs(Instant createdTs) {
        this.createdTs = createdTs;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public int getContainerCount() {
        return containerCount;
    }

    public void setContainerCount(int containerCount) {
        this.containerCount = containerCount;
    }

    public BigDecimal getSumInsured() {
        return sumInsured;
    }

    public void setSumInsured(BigDecimal sumInsured) {
        this.sumInsured = sumInsured;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getReserveAmount() {
        return reserveAmount;
    }

    public void setReserveAmount(BigDecimal reserveAmount) {
        this.reserveAmount = reserveAmount;
    }

    /**
     * Broker inspection loads for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinTolerance(int quantity) {
        final int limit = 20000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Broker inspection reports on for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinTolerance2(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Broker inspection reverses when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinAuthority(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Broker inspection reports on for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinAppetite(BigDecimal reserveAmount) {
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
     * Broker inspection extracts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinAuthority2(int containerCount) {
        final int limit = 1000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Broker inspection posts for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinLimit(int containerCount) {
        final int limit = 20000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Broker inspection loads before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinTolerance3(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Broker inspection validates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinCapacity(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Broker inspection re-rates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinAppetite2(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Broker inspection reports on for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinTolerance4(int quantity) {
        final int limit = 20000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

}
