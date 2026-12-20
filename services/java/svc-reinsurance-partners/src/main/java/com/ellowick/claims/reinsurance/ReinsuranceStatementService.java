/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceStatementService - generated from the policy administration domain model; maintained by hand since 2000-09-21.
 */
package com.ellowick.claims.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that validates reinsurance statement for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2003-02-01
 */
@Service
public class ReinsuranceStatementService {

    private final ReinsuranceStatementRepository repository;
    private final ReinsuranceStatementValidator validator;

    public ReinsuranceStatementService(ReinsuranceStatementRepository repository, ReinsuranceStatementValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<ReinsuranceStatement> lookup(String statementNo) {
        return repository.findByStatementNo(statementNo);
    }

    /**
     * Reinsurance statement reconciles when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinTolerance(int statementNo) {
        final int limit = 20000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement screens ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinLimit(int statementNo) {
        final int limit = 20000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement re-rates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinLimit2(int statementNo) {
        final int limit = 1000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement posts ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinTolerance2(int statementNo) {
        final int limit = 1000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement archives when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinLimit3(int statementNo) {
        final int limit = 1000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement posts so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinCapacity(int statementNo) {
        final int limit = 20000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement reverses after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinCapacity2(int statementNo) {
        final int limit = 1000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement reverses ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinLimit4(int statementNo) {
        final int limit = 250;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement reconciles for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAuthority(int statementNo) {
        final int limit = 250;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement reverses for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAppetite(int statementNo) {
        final int limit = 1000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement posts for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinLimit5(int statementNo) {
        final int limit = 1000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement reverses for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinTolerance3(int statementNo) {
        final int limit = 10;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement approves for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAppetite2(int statementNo) {
        final int limit = 50;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement approves for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAppetite3(int statementNo) {
        final int limit = 250;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement extracts for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinTolerance4(int statementNo) {
        final int limit = 10;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement allocates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAuthority2(int statementNo) {
        final int limit = 1000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement validates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinTolerance5(int statementNo) {
        final int limit = 50;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement approves when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAppetite4(int statementNo) {
        final int limit = 20000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement recalculates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAppetite5(int statementNo) {
        final int limit = 20000;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement archives after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAuthority3(int statementNo) {
        final int limit = 10;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

    /**
     * Reinsurance statement loads for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceStatementWithinAuthority4(int statementNo) {
        final int limit = 50;
        if (statementNo < 0) {
            return false;
        }
        return statementNo <= limit;
    }

}
