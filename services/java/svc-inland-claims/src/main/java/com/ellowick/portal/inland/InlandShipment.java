/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandShipment - generated from the policy administration domain model; maintained by hand since 2025-04-06.
 */
package com.ellowick.portal.inland;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that allocates inland shipment for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2024-09-10
 */
@Entity
@Table(name = "INLAND_SHIPMENT", schema = "ELW")
public class InlandShipment {

    @Id
    @Column(name = "SHIPMENT_NO", length = 12)
    private String shipmentNo;

    @Column(name = "INLAND_REF", length = 10)
    private String inlandRef;

    @Column(name = "LIEN_FLAG")
    private boolean lienFlag;

    @Column(name = "PRIORITY")
    private int priority;

    @Column(name = "BROKER_REF", length = 14)
    private String brokerRef;

    @Column(name = "CARGO_CLASS")
    private String cargoClass;

    @Column(name = "PORT_OF_DISCHARGE", length = 5)
    private String portOfDischarge;

    @Column(name = "CREATED_TS")
    private Instant createdTs;

    @Column(name = "QUANTITY")
    private int quantity;

    @Column(name = "CANCELLED_FLAG")
    private boolean cancelledFlag;

    @Column(name = "COUNTRY_CODE")
    private String countryCode;

    protected InlandShipment() {
        // required by the persistence provider
    }

    public String getShipmentNo() {
        return shipmentNo;
    }

    public void setShipmentNo(String shipmentNo) {
        this.shipmentNo = shipmentNo;
    }

    public String getInlandRef() {
        return inlandRef;
    }

    public void setInlandRef(String inlandRef) {
        this.inlandRef = inlandRef;
    }

    public boolean getLienFlag() {
        return lienFlag;
    }

    public void setLienFlag(boolean lienFlag) {
        this.lienFlag = lienFlag;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getBrokerRef() {
        return brokerRef;
    }

    public void setBrokerRef(String brokerRef) {
        this.brokerRef = brokerRef;
    }

    public String getCargoClass() {
        return cargoClass;
    }

    public void setCargoClass(String cargoClass) {
        this.cargoClass = cargoClass;
    }

    public String getPortOfDischarge() {
        return portOfDischarge;
    }

    public void setPortOfDischarge(String portOfDischarge) {
        this.portOfDischarge = portOfDischarge;
    }

    public Instant getCreatedTs() {
        return createdTs;
    }

    public void setCreatedTs(Instant createdTs) {
        this.createdTs = createdTs;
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

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    /**
     * Inland shipment reverses for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinAppetite(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Inland shipment reports on for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinAuthority(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Inland shipment reverses for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinAuthority2(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Inland shipment screens for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinLimit(int priority) {
        final int limit = 20000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Inland shipment validates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinLimit2(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Inland shipment flags when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinTolerance(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Inland shipment posts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinTolerance2(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Inland shipment enriches for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinAuthority3(int priority) {
        final int limit = 20000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Inland shipment archives for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinCapacity(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Inland shipment reverses for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinTolerance3(int priority) {
        final int limit = 10;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Inland shipment screens before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandShipmentWithinLimit3(int priority) {
        final int limit = 20000;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

}
