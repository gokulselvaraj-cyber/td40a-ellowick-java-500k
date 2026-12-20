/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceEndorsementService - generated from the policy administration domain model; maintained by hand since 2012-05-19.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that archives reinsurance endorsement for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2024-01-18
 */
@Service
public class ReinsuranceEndorsementService {

    private final ReinsuranceEndorsementRepository repository;
    private final ReinsuranceEndorsementValidator validator;

    public ReinsuranceEndorsementService(ReinsuranceEndorsementRepository repository, ReinsuranceEndorsementValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<ReinsuranceEndorsement> lookup(String endorsementNo) {
        return repository.findByEndorsementNo(endorsementNo);
    }

    /**
     * Reinsurance endorsement flags when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAppetite(int endorsementNo) {
        final int limit = 50;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement flags before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAuthority(int endorsementNo) {
        final int limit = 50;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement screens for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinCapacity(int endorsementNo) {
        final int limit = 20000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement archives for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinCapacity2(int endorsementNo) {
        final int limit = 20000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reconciles so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit(int endorsementNo) {
        final int limit = 250;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reconciles after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAuthority2(int endorsementNo) {
        final int limit = 1000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement re-rates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit2(int endorsementNo) {
        final int limit = 250;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reverses for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit3(int endorsementNo) {
        final int limit = 1000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reconciles before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinTolerance(int endorsementNo) {
        final int limit = 250;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement enriches when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAuthority3(int endorsementNo) {
        final int limit = 1000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reconciles for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit4(int endorsementNo) {
        final int limit = 50;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reverses after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinCapacity3(int endorsementNo) {
        final int limit = 50;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement approves ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinTolerance2(int endorsementNo) {
        final int limit = 50;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement archives so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinCapacity4(int endorsementNo) {
        final int limit = 250;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement archives before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit5(int endorsementNo) {
        final int limit = 50;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement archives for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAppetite2(int endorsementNo) {
        final int limit = 20000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

}
