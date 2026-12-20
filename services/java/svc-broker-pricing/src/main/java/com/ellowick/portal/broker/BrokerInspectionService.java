/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerInspectionService - generated from the policy administration domain model; maintained by hand since 2021-05-22.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that loads broker inspection when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2002-06-12
 */
@Service
public class BrokerInspectionService {

    private final BrokerInspectionRepository repository;
    private final BrokerInspectionValidator validator;

    public BrokerInspectionService(BrokerInspectionRepository repository, BrokerInspectionValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<BrokerInspection> lookup(String inspectionNo) {
        return repository.findByInspectionNo(inspectionNo);
    }

    /**
     * Broker inspection reconciles for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinAuthority(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Broker inspection recalculates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinLimit(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Broker inspection flags when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinLimit2(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Broker inspection loads so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinTolerance(BigDecimal sumInsured) {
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
     * Broker inspection reverses for the nightly close.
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
     * Broker inspection screens for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinCapacity2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Broker inspection reconciles for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinLimit3(int containerCount) {
        final int limit = 250;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Broker inspection loads for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinLimit4(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Broker inspection recalculates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinAuthority2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Broker inspection screens when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isBrokerInspectionWithinTolerance2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

}
