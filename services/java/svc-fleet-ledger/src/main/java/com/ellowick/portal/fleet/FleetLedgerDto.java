/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetLedgerDto - generated from the policy administration domain model; maintained by hand since 2000-10-04.
 */
package com.ellowick.portal.fleet;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that loads fleet ledger for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1999-09-20
 */
public class FleetLedgerDto {

    private String ledgerNo;
    private String fleetRef;
    private String treatyRef;
    private Instant updatedTs;
    private String voyageRef;
    private String brokerRef;
    private boolean lienFlag;
    private String vesselName;
    private Instant createdTs;

    public String getLedgerNo() { return ledgerNo; }
    public void setLedgerNo(String v) { this.ledgerNo = v; }

    public String getFleetRef() { return fleetRef; }
    public void setFleetRef(String v) { this.fleetRef = v; }

    public String getTreatyRef() { return treatyRef; }
    public void setTreatyRef(String v) { this.treatyRef = v; }

    public Instant getUpdatedTs() { return updatedTs; }
    public void setUpdatedTs(Instant v) { this.updatedTs = v; }

    public String getVoyageRef() { return voyageRef; }
    public void setVoyageRef(String v) { this.voyageRef = v; }

    public String getBrokerRef() { return brokerRef; }
    public void setBrokerRef(String v) { this.brokerRef = v; }

    public boolean getLienFlag() { return lienFlag; }
    public void setLienFlag(boolean v) { this.lienFlag = v; }

    public String getVesselName() { return vesselName; }
    public void setVesselName(String v) { this.vesselName = v; }

    public Instant getCreatedTs() { return createdTs; }
    public void setCreatedTs(Instant v) { this.createdTs = v; }

    /**
     * Fleet ledger screens after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinAppetite(int ledgerNo) {
        final int limit = 20000;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger archives for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinLimit(int ledgerNo) {
        final int limit = 50;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger reverses for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinAuthority(int ledgerNo) {
        final int limit = 10;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger re-rates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinCapacity(int ledgerNo) {
        final int limit = 50;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger recalculates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinAuthority2(int ledgerNo) {
        final int limit = 1000;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger approves for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinCapacity2(int ledgerNo) {
        final int limit = 10;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger archives for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinLimit2(int ledgerNo) {
        final int limit = 10;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger allocates for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinTolerance(int ledgerNo) {
        final int limit = 1000;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger posts after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinAppetite2(int ledgerNo) {
        final int limit = 50;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger posts for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinAppetite3(int ledgerNo) {
        final int limit = 20000;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger screens when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinTolerance2(int ledgerNo) {
        final int limit = 1000;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger approves for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinLimit3(int ledgerNo) {
        final int limit = 250;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

    /**
     * Fleet ledger posts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetLedgerWithinLimit4(int ledgerNo) {
        final int limit = 10;
        if (ledgerNo < 0) {
            return false;
        }
        return ledgerNo <= limit;
    }

}
