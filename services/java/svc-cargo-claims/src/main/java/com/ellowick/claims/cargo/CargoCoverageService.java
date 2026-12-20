/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCoverageService - generated from the policy administration domain model; maintained by hand since 2024-07-05.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that recalculates cargo coverage for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2010-12-06
 */
@Service
public class CargoCoverageService {

    private final CargoCoverageRepository repository;
    private final CargoCoverageValidator validator;

    public CargoCoverageService(CargoCoverageRepository repository, CargoCoverageValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<CargoCoverage> lookup(String coverageNo) {
        return repository.findByCoverageNo(coverageNo);
    }

    /**
     * Cargo coverage posts after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinLimit(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage archives for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinTolerance(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage enriches when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinAuthority(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage flags after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinLimit2(int containerCount) {
        final int limit = 20000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Cargo coverage reconciles so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinCapacity(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage reverses for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinCapacity2(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage enriches for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinAppetite(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage validates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinAppetite2(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage extracts for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinLimit3(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage flags so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinAppetite3(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage extracts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinTolerance2(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage loads ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinAuthority2(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage reports on for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinAppetite4(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage validates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinAuthority3(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage approves for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinTolerance3(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage reconciles for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinAuthority4(BigDecimal grossAmount) {
        if (grossAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (grossAmount.signum() < 0) {
            return false;
        }
        return grossAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo coverage loads once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoCoverageWithinTolerance4(int containerCount) {
        final int limit = 1000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

}
