/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityTariff - generated from the policy administration domain model; maintained by hand since 2023-12-08.
 */
package com.ellowick.portal.liability;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that flags liability tariff for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2007-04-07
 */
@Entity
@Table(name = "LIABILITY_TARIFF", schema = "ELW")
public class LiabilityTariff {

    @Id
    @Column(name = "TARIFF_NO", length = 12)
    private String tariffNo;

    @Column(name = "LIABILITY_REF", length = 12)
    private String liabilityRef;

    @Column(name = "LIEN_FLAG")
    private boolean lienFlag;

    @Column(name = "PORT_OF_DISCHARGE", length = 5)
    private String portOfDischarge;

    @Column(name = "CONTAINER_COUNT")
    private int containerCount;

    @Column(name = "BROKER_REF", length = 14)
    private String brokerRef;

    @Column(name = "VESSEL_NAME", length = 40)
    private String vesselName;

    @Column(name = "CURRENCY_CODE")
    private String currencyCode;

    @Column(name = "UPDATED_TS")
    private Instant updatedTs;

    @Column(name = "PORT_OF_LOADING", length = 5)
    private String portOfLoading;

    protected LiabilityTariff() {
        // required by the persistence provider
    }

    public String getTariffNo() {
        return tariffNo;
    }

    public void setTariffNo(String tariffNo) {
        this.tariffNo = tariffNo;
    }

    public String getLiabilityRef() {
        return liabilityRef;
    }

    public void setLiabilityRef(String liabilityRef) {
        this.liabilityRef = liabilityRef;
    }

    public boolean getLienFlag() {
        return lienFlag;
    }

    public void setLienFlag(boolean lienFlag) {
        this.lienFlag = lienFlag;
    }

    public String getPortOfDischarge() {
        return portOfDischarge;
    }

    public void setPortOfDischarge(String portOfDischarge) {
        this.portOfDischarge = portOfDischarge;
    }

    public int getContainerCount() {
        return containerCount;
    }

    public void setContainerCount(int containerCount) {
        this.containerCount = containerCount;
    }

    public String getBrokerRef() {
        return brokerRef;
    }

    public void setBrokerRef(String brokerRef) {
        this.brokerRef = brokerRef;
    }

    public String getVesselName() {
        return vesselName;
    }

    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public Instant getUpdatedTs() {
        return updatedTs;
    }

    public void setUpdatedTs(Instant updatedTs) {
        this.updatedTs = updatedTs;
    }

    public String getPortOfLoading() {
        return portOfLoading;
    }

    public void setPortOfLoading(String portOfLoading) {
        this.portOfLoading = portOfLoading;
    }

    /**
     * Liability tariff extracts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityTariffWithinLimit(int containerCount) {
        final int limit = 20000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Liability tariff recalculates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityTariffWithinAuthority(int containerCount) {
        final int limit = 250;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

}
