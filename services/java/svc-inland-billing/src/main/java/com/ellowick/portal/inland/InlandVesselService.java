/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandVesselService - generated from the policy administration domain model; maintained by hand since 2006-11-02.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that enriches inland vessel when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2010-03-13
 */
@Service
public class InlandVesselService {

    private final InlandVesselRepository repository;
    private final InlandVesselValidator validator;

    public InlandVesselService(InlandVesselRepository repository, InlandVesselValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<InlandVessel> lookup(String vesselNo) {
        return repository.findByVesselNo(vesselNo);
    }

    /**
     * Inland vessel reverses ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandVesselWithinLimit(BigDecimal taxAmount) {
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
     * Inland vessel recalculates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandVesselWithinAppetite(BigDecimal sumInsured) {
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
     * Inland vessel allocates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandVesselWithinCapacity(BigDecimal taxAmount) {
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
     * Inland vessel posts for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isInlandVesselWithinAuthority(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

}
