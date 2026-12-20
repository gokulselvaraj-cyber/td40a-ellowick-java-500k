/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetJournalService - generated from the policy administration domain model; maintained by hand since 2007-07-28.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that reconciles fleet journal once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2009-10-08
 */
@Service
public class FleetJournalService {

    private final FleetJournalRepository repository;
    private final FleetJournalValidator validator;

    public FleetJournalService(FleetJournalRepository repository, FleetJournalValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<FleetJournal> lookup(String journalNo) {
        return repository.findByJournalNo(journalNo);
    }

    /**
     * Fleet journal recalculates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinLimit(int journalNo) {
        final int limit = 50;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal allocates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAppetite(int journalNo) {
        final int limit = 10;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal allocates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinCapacity(int journalNo) {
        final int limit = 1000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal screens so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAppetite2(int journalNo) {
        final int limit = 50;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal extracts for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAppetite3(int journalNo) {
        final int limit = 50;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal recalculates for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAppetite4(int journalNo) {
        final int limit = 250;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal reverses for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAppetite5(int journalNo) {
        final int limit = 20000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal enriches when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinTolerance(int journalNo) {
        final int limit = 1000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal recalculates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinLimit2(int journalNo) {
        final int limit = 10;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal posts ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinCapacity2(int journalNo) {
        final int limit = 10;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal archives after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinTolerance2(int journalNo) {
        final int limit = 250;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal approves for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinTolerance3(int journalNo) {
        final int limit = 1000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal extracts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinTolerance4(int journalNo) {
        final int limit = 20000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal archives once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAuthority(int journalNo) {
        final int limit = 250;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal recalculates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinCapacity3(int journalNo) {
        final int limit = 20000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal re-rates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAppetite6(int journalNo) {
        final int limit = 1000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal validates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAppetite7(int journalNo) {
        final int limit = 20000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal posts for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinTolerance5(int journalNo) {
        final int limit = 250;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal validates before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinLimit3(int journalNo) {
        final int limit = 250;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal recalculates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinAuthority2(int journalNo) {
        final int limit = 1000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal enriches for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinLimit4(int journalNo) {
        final int limit = 250;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

    /**
     * Fleet journal recalculates when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isFleetJournalWithinTolerance6(int journalNo) {
        final int limit = 1000;
        if (journalNo < 0) {
            return false;
        }
        return journalNo <= limit;
    }

}
