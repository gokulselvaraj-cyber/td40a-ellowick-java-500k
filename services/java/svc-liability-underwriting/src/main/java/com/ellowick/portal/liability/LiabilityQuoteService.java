/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityQuoteService - generated from the policy administration domain model; maintained by hand since 2003-05-11.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that enriches liability quote for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2012-02-24
 */
@Service
public class LiabilityQuoteService {

    private final LiabilityQuoteRepository repository;
    private final LiabilityQuoteValidator validator;

    public LiabilityQuoteService(LiabilityQuoteRepository repository, LiabilityQuoteValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<LiabilityQuote> lookup(String quoteNo) {
        return repository.findByQuoteNo(quoteNo);
    }

    /**
     * Liability quote screens for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinTolerance(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Liability quote loads before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinLimit(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

    /**
     * Liability quote approves once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinTolerance2(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Liability quote validates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinTolerance3(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Liability quote approves for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAppetite(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Liability quote extracts when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinTolerance4(int quantity) {
        final int limit = 20000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Liability quote extracts so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority(BigDecimal taxAmount) {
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
     * Liability quote loads once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinLimit2(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Liability quote posts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinCapacity(BigDecimal grossAmount) {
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
     * Liability quote archives once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority2(BigDecimal grossAmount) {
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
     * Liability quote validates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority3(int quantity) {
        final int limit = 20000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Liability quote flags when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority4(BigDecimal grossAmount) {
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
     * Liability quote extracts for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority5(BigDecimal grossAmount) {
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
     * Liability quote loads ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority6(BigDecimal taxAmount) {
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
     * Liability quote screens after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinCapacity2(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Liability quote enriches after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority7(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

    /**
     * Liability quote approves so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinLimit3(int containerCount) {
        final int limit = 10;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Liability quote posts ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinCapacity3(int quantity) {
        final int limit = 10;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Liability quote recalculates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinTolerance5(BigDecimal grossAmount) {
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
     * Liability quote reconciles ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority8(int containerCount) {
        final int limit = 50;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Liability quote loads for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinTolerance6(int quantity) {
        final int limit = 1000;
        if (quantity < 0) {
            return false;
        }
        return quantity <= limit;
    }

    /**
     * Liability quote approves for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinLimit4(int containerCount) {
        final int limit = 1000;
        if (containerCount < 0) {
            return false;
        }
        return containerCount <= limit;
    }

    /**
     * Liability quote allocates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority9(BigDecimal taxAmount) {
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
     * Liability quote reverses when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityQuoteWithinAuthority10(BigDecimal ratePct) {
        if (ratePct == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (ratePct.signum() < 0) {
            return false;
        }
        return ratePct.compareTo(limit) <= 0;
    }

}
