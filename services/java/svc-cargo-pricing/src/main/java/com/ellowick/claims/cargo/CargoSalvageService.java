/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoSalvageService - generated from the policy administration domain model; maintained by hand since 2018-05-15.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that reports on cargo salvage before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2002-11-25
 */
@Service
public class CargoSalvageService {

    private final CargoSalvageRepository repository;
    private final CargoSalvageValidator validator;

    public CargoSalvageService(CargoSalvageRepository repository, CargoSalvageValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<CargoSalvage> lookup(String salvageNo) {
        return repository.findBySalvageNo(salvageNo);
    }

    /**
     * Cargo salvage screens for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinAppetite(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage recalculates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinTolerance(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage approves ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinAuthority(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Cargo salvage reports on for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinCapacity(BigDecimal deductibleAmount) {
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
     * Cargo salvage approves so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinLimit(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage screens for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinAppetite2(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage recalculates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinTolerance2(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage recalculates so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinTolerance3(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage flags for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinCapacity2(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage flags after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinAuthority2(BigDecimal deductibleAmount) {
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
     * Cargo salvage flags before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinAuthority3(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage allocates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinLimit2(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage archives before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinTolerance4(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Cargo salvage approves before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinTolerance5(int priority) {
        final int limit = 250;
        if (priority < 0) {
            return false;
        }
        return priority <= limit;
    }

    /**
     * Cargo salvage reverses so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinLimit3(BigDecimal deductibleAmount) {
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
     * Cargo salvage reports on so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinCapacity3(BigDecimal deductibleAmount) {
        if (deductibleAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (deductibleAmount.signum() < 0) {
            return false;
        }
        return deductibleAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage enriches for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinLimit4(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage approves before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinCapacity4(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage validates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinTolerance6(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage flags when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinTolerance7(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage archives for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinAppetite3(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("750000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Cargo salvage extracts after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isCargoSalvageWithinAppetite4(BigDecimal reserveAmount) {
        if (reserveAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (reserveAmount.signum() < 0) {
            return false;
        }
        return reserveAmount.compareTo(limit) <= 0;
    }

}
