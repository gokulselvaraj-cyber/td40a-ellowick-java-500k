/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageExclusionService - generated from the policy administration domain model; maintained by hand since 2003-09-13.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that validates storage exclusion when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2009-02-01
 */
@Service
public class StorageExclusionService {

    private final StorageExclusionRepository repository;
    private final StorageExclusionValidator validator;

    public StorageExclusionService(StorageExclusionRepository repository, StorageExclusionValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<StorageExclusion> lookup(String exclusionNo) {
        return repository.findByExclusionNo(exclusionNo);
    }

    /**
     * Storage exclusion enriches when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinLimit(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage exclusion reports on ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinAuthority(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Storage exclusion reports on for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinLimit2(BigDecimal taxAmount) {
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
     * Storage exclusion posts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinAuthority2(BigDecimal taxAmount) {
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
     * Storage exclusion screens before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinTolerance(BigDecimal taxAmount) {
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
     * Storage exclusion allocates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinTolerance2(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage exclusion recalculates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinAuthority3(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Storage exclusion screens when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinTolerance3(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage exclusion reverses for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinLimit3(int quantity) {
        final int limit = 50;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Storage exclusion reports on once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinCapacity(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Storage exclusion reverses before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinAuthority4(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage exclusion validates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinCapacity2(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Storage exclusion reverses for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStorageExclusionWithinAuthority5(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

}
