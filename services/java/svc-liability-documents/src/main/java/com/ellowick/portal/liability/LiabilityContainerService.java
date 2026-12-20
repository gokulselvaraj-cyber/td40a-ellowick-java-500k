/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityContainerService - generated from the policy administration domain model; maintained by hand since 2023-12-07.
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
 * Component that archives liability container before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2008-03-11
 */
@Service
public class LiabilityContainerService {

    private final LiabilityContainerRepository repository;
    private final LiabilityContainerValidator validator;

    public LiabilityContainerService(LiabilityContainerRepository repository, LiabilityContainerValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<LiabilityContainer> lookup(String containerNo) {
        return repository.findByContainerNo(containerNo);
    }

    /**
     * Liability container enriches for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinCapacity(int containerNo) {
        final int limit = 250;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container extracts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinTolerance(int containerNo) {
        final int limit = 50;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container allocates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinCapacity2(int containerNo) {
        final int limit = 20000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container loads when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinCapacity3(int containerNo) {
        final int limit = 20000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container extracts for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinTolerance2(int containerNo) {
        final int limit = 250;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container recalculates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinTolerance3(int containerNo) {
        final int limit = 250;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container posts when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinCapacity4(int containerNo) {
        final int limit = 20000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container enriches after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinAuthority(int containerNo) {
        final int limit = 1000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container loads after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinAppetite(int containerNo) {
        final int limit = 1000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container approves for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinCapacity5(int containerNo) {
        final int limit = 50;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container reconciles after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinAppetite2(int containerNo) {
        final int limit = 20000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container archives for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinAppetite3(int containerNo) {
        final int limit = 20000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container flags before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinCapacity6(int containerNo) {
        final int limit = 50;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container reverses once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinAppetite4(int containerNo) {
        final int limit = 10;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container validates when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinCapacity7(int containerNo) {
        final int limit = 50;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container enriches for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinAuthority2(int containerNo) {
        final int limit = 20000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container screens for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinLimit(int containerNo) {
        final int limit = 1000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container loads ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinCapacity8(int containerNo) {
        final int limit = 50;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container posts for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinAuthority3(int containerNo) {
        final int limit = 20000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container recalculates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinAppetite5(int containerNo) {
        final int limit = 1000;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

    /**
     * Liability container archives when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isLiabilityContainerWithinLimit2(int containerNo) {
        final int limit = 10;
        if (containerNo < 0) {
            return false;
        }
        return containerNo <= limit;
    }

}
