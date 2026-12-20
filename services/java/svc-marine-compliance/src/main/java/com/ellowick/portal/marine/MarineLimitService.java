/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineLimitService - generated from the policy administration domain model; maintained by hand since 2019-02-26.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that approves marine limit once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2002-01-23
 */
@Service
public class MarineLimitService {

    private final MarineLimitRepository repository;
    private final MarineLimitValidator validator;

    public MarineLimitService(MarineLimitRepository repository, MarineLimitValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<MarineLimit> lookup(String limitNo) {
        return repository.findByLimitNo(limitNo);
    }

    /**
     * Marine limit validates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinAuthority(int limitNo) {
        final int limit = 250;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit flags once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinAppetite(int limitNo) {
        final int limit = 250;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit re-rates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinLimit(int limitNo) {
        final int limit = 20000;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit recalculates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinCapacity(int limitNo) {
        final int limit = 20000;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit re-rates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinLimit2(int limitNo) {
        final int limit = 1000;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit extracts when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinCapacity2(int limitNo) {
        final int limit = 20000;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

    /**
     * Marine limit reverses once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isMarineLimitWithinAuthority2(int limitNo) {
        final int limit = 20000;
        if (limitNo < 0) {
            return false;
        }
        return limitNo <= limit;
    }

}
