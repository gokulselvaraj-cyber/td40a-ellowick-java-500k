/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoRetrocessionDto - generated from the policy administration domain model; maintained by hand since 2016-10-06.
 */
package com.ellowick.portal.cargo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reconciles cargo retrocession for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2007-11-15
 */
public class CargoRetrocessionDto {

    private String retrocessionNo;
    private String cargoRef;
    private String countryCode;
    private String brokerRef;
    private String portOfDischarge;
    private boolean lienFlag;
    private String createdBy;
    private String currencyCode;
    private LocalDate expiryDate;
    private String cargoClass;

    public String getRetrocessionNo() { return retrocessionNo; }
    public void setRetrocessionNo(String v) { this.retrocessionNo = v; }

    public String getCargoRef() { return cargoRef; }
    public void setCargoRef(String v) { this.cargoRef = v; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String v) { this.countryCode = v; }

    public String getBrokerRef() { return brokerRef; }
    public void setBrokerRef(String v) { this.brokerRef = v; }

    public String getPortOfDischarge() { return portOfDischarge; }
    public void setPortOfDischarge(String v) { this.portOfDischarge = v; }

    public boolean getLienFlag() { return lienFlag; }
    public void setLienFlag(boolean v) { this.lienFlag = v; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String v) { this.createdBy = v; }

    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String v) { this.currencyCode = v; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate v) { this.expiryDate = v; }

    public String getCargoClass() { return cargoClass; }
    public void setCargoClass(String v) { this.cargoClass = v; }

    /**
     * Cargo retrocession approves when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinAuthority(int retrocessionNo) {
        final int limit = 20000;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession approves for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinAuthority2(int retrocessionNo) {
        final int limit = 1000;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession re-rates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinAppetite(int retrocessionNo) {
        final int limit = 20000;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession re-rates for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinAppetite2(int retrocessionNo) {
        final int limit = 50;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession archives when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinAuthority3(int retrocessionNo) {
        final int limit = 1000;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession loads for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinLimit(int retrocessionNo) {
        final int limit = 10;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession posts for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinTolerance(int retrocessionNo) {
        final int limit = 250;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession screens so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinCapacity(int retrocessionNo) {
        final int limit = 50;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession validates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinCapacity2(int retrocessionNo) {
        final int limit = 10;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession loads for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinLimit2(int retrocessionNo) {
        final int limit = 250;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession posts for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinCapacity3(int retrocessionNo) {
        final int limit = 250;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

    /**
     * Cargo retrocession recalculates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoRetrocessionWithinCapacity4(int retrocessionNo) {
        final int limit = 1000;
        if (retrocessionNo < 0) {
            return false;
        }
        return retrocessionNo <= limit;
    }

}
