/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreExposure - generated from the policy administration domain model; maintained by hand since 2025-10-16.
 */
package com.ellowick.claims.offshore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that validates offshore exposure ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2003-03-24
 */
@Entity
@Table(name = "OFFSHORE_EXPOSURE", schema = "ELW")
public class OffshoreExposure {

    @Id
    @Column(name = "EXPOSURE_NO", length = 12)
    private String exposureNo;

    @Column(name = "OFFSHORE_REF", length = 16)
    private String offshoreRef;

    @Column(name = "SUM_INSURED")
    private BigDecimal sumInsured;

    @Column(name = "PERIL_CODE")
    private String perilCode;

    @Column(name = "PORT_OF_LOADING", length = 5)
    private String portOfLoading;

    @Column(name = "PRIORITY")
    private int priority;

    @Column(name = "TAX_AMOUNT")
    private BigDecimal taxAmount;

    @Column(name = "CONTACT_EMAIL", length = 80)
    private String contactEmail;

    @Column(name = "CURRENCY_CODE")
    private String currencyCode;

    protected OffshoreExposure() {
        // required by the persistence provider
    }

    public String getExposureNo() {
        return exposureNo;
    }

    public void setExposureNo(String exposureNo) {
        this.exposureNo = exposureNo;
    }

    public String getOffshoreRef() {
        return offshoreRef;
    }

    public void setOffshoreRef(String offshoreRef) {
        this.offshoreRef = offshoreRef;
    }

    public BigDecimal getSumInsured() {
        return sumInsured;
    }

    public void setSumInsured(BigDecimal sumInsured) {
        this.sumInsured = sumInsured;
    }

    public String getPerilCode() {
        return perilCode;
    }

    public void setPerilCode(String perilCode) {
        this.perilCode = perilCode;
    }

    public String getPortOfLoading() {
        return portOfLoading;
    }

    public void setPortOfLoading(String portOfLoading) {
        this.portOfLoading = portOfLoading;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

}
