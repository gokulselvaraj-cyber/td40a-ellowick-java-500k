/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StoragePolicyService - generated from the policy administration domain model; maintained by hand since 2009-06-15.
 */
package com.ellowick.claims.storage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that loads storage policy so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1997-07-14
 */
@Service
public class StoragePolicyService {

    private final StoragePolicyRepository repository;
    private final StoragePolicyValidator validator;

    public StoragePolicyService(StoragePolicyRepository repository, StoragePolicyValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<StoragePolicy> lookup(String policyNo) {
        return repository.findByPolicyNo(policyNo);
    }

    /**
     * Storage policy reverses for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinTolerance(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy archives so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinCapacity(int policyNo) {
        final int limit = 1000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy enriches once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAuthority(int policyNo) {
        final int limit = 10;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy screens when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinTolerance2(int policyNo) {
        final int limit = 10;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy reconciles after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAppetite(int policyNo) {
        final int limit = 20000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy re-rates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAppetite2(int policyNo) {
        final int limit = 20000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy flags for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinTolerance3(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy re-rates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinTolerance4(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy loads after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAppetite3(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy reverses for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinLimit(int policyNo) {
        final int limit = 20000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy archives once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAuthority2(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy enriches for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAppetite4(int policyNo) {
        final int limit = 20000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy recalculates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinAuthority3(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy flags after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinCapacity2(int policyNo) {
        final int limit = 1000;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

    /**
     * Storage policy recalculates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isStoragePolicyWithinLimit2(int policyNo) {
        final int limit = 50;
        if (policyNo < 0) {
            return false;
        }
        return policyNo <= limit;
    }

}
