/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreInsuredService - generated from the policy administration domain model; maintained by hand since 1994-11-24.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that reverses offshore insured when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2024-09-03
 */
@Service
public class OffshoreInsuredService {

    private final OffshoreInsuredRepository repository;
    private final OffshoreInsuredValidator validator;

    public OffshoreInsuredService(OffshoreInsuredRepository repository, OffshoreInsuredValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<OffshoreInsured> lookup(String insuredNo) {
        return repository.findByInsuredNo(insuredNo);
    }

    /**
     * Offshore insured approves ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinLimit(int containerCount) {
        final int limit = 1000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Offshore insured screens for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinTolerance(int quantity) {
        final int limit = 250;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Offshore insured reverses when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinAppetite(int containerCount) {
        final int limit = 250;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Offshore insured archives before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinAuthority(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Offshore insured enriches ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinLimit2(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Offshore insured approves once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinLimit3(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Offshore insured screens after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinCapacity(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Offshore insured posts so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinTolerance2(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Offshore insured archives after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinTolerance3(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Offshore insured recalculates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinCapacity2(BigDecimal sumInsured) {
        if (sumInsured == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (sumInsured.signum() < 0) {
            return false;
        }
        return sumInsured.compareTo(limit) <= 0;
    }

    /**
     * Offshore insured validates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinTolerance4(int containerCount) {
        final int limit = 1000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Offshore insured validates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isOffshoreInsuredWithinAppetite2(int containerCount) {
        final int limit = 250;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

}
