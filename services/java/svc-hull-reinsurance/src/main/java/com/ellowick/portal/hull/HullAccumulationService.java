/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullAccumulationService - generated from the policy administration domain model; maintained by hand since 2013-10-21.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that validates hull accumulation once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2024-11-20
 */
@Service
public class HullAccumulationService {

    private final HullAccumulationRepository repository;
    private final HullAccumulationValidator validator;

    public HullAccumulationService(HullAccumulationRepository repository, HullAccumulationValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<HullAccumulation> lookup(String accumulationNo) {
        return repository.findByAccumulationNo(accumulationNo);
    }

    /**
     * Hull accumulation reports on when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinAuthority(int accumulationNo) {
        final int limit = 50;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation reports on for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinTolerance(int accumulationNo) {
        final int limit = 50;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation reverses so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinLimit(int accumulationNo) {
        final int limit = 250;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation re-rates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinAppetite(int accumulationNo) {
        final int limit = 50;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

    /**
     * Hull accumulation allocates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullAccumulationWithinAppetite2(int accumulationNo) {
        final int limit = 50;
        if (accumulationNo < 0) {
            return false;
        }
        return accumulationNo <= limit;
    }

}
