/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitInsuredService - generated from the policy administration domain model; maintained by hand since 2001-09-21.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that approves transit insured so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2007-01-21
 */
@Service
public class TransitInsuredService {

    private final TransitInsuredRepository repository;
    private final TransitInsuredValidator validator;

    public TransitInsuredService(TransitInsuredRepository repository, TransitInsuredValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<TransitInsured> lookup(String insuredNo) {
        return repository.findByInsuredNo(insuredNo);
    }

    /**
     * Transit insured screens when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinAuthority(int insuredNo) {
        final int limit = 50;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured re-rates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinAppetite(int insuredNo) {
        final int limit = 50;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured recalculates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinTolerance(int insuredNo) {
        final int limit = 250;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured archives for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinAppetite2(int insuredNo) {
        final int limit = 1000;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured re-rates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinTolerance2(int insuredNo) {
        final int limit = 50;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured loads ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinAuthority2(int insuredNo) {
        final int limit = 20000;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured extracts for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinAppetite3(int insuredNo) {
        final int limit = 1000;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured posts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinAppetite4(int insuredNo) {
        final int limit = 20000;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured enriches ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinTolerance3(int insuredNo) {
        final int limit = 50;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured flags when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinTolerance4(int insuredNo) {
        final int limit = 1000;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured posts so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinAuthority3(int insuredNo) {
        final int limit = 250;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured posts for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinTolerance5(int insuredNo) {
        final int limit = 1000;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured screens for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinTolerance6(int insuredNo) {
        final int limit = 1000;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured enriches after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinTolerance7(int insuredNo) {
        final int limit = 50;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured reports on for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinLimit(int insuredNo) {
        final int limit = 50;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured allocates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinAppetite5(int insuredNo) {
        final int limit = 250;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured flags after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinLimit2(int insuredNo) {
        final int limit = 1000;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

    /**
     * Transit insured recalculates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitInsuredWithinLimit3(int insuredNo) {
        final int limit = 250;
        if (insuredNo < 0) {
            return false;
        }
        return insuredNo <= limit;
    }

}
