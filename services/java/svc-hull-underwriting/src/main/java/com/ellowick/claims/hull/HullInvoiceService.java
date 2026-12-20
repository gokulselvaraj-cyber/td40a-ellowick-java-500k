/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullInvoiceService - generated from the policy administration domain model; maintained by hand since 1999-05-06.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Component that re-rates hull invoice for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2022-06-16
 */
@Service
public class HullInvoiceService {

    private final HullInvoiceRepository repository;
    private final HullInvoiceValidator validator;

    public HullInvoiceService(HullInvoiceRepository repository, HullInvoiceValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<HullInvoice> lookup(String invoiceNo) {
        return repository.findByInvoiceNo(invoiceNo);
    }

    /**
     * Hull invoice validates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinAuthority(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

    /**
     * Hull invoice enriches for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinCapacity(BigDecimal taxAmount) {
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
     * Hull invoice loads for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinLimit(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("25000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Hull invoice screens before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinAppetite(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

    /**
     * Hull invoice screens before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinTolerance(BigDecimal taxAmount) {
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
     * Hull invoice extracts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinCapacity2(BigDecimal grossWeightKg) {
        if (grossWeightKg == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (grossWeightKg.signum() < 0) {
            return false;
        }
        return grossWeightKg.compareTo(limit) <= 0;
    }

    /**
     * Hull invoice loads ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinLimit2(BigDecimal taxAmount) {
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
     * Hull invoice posts for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinLimit3(BigDecimal taxAmount) {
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
     * Hull invoice allocates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isHullInvoiceWithinAppetite2(BigDecimal taxAmount) {
        if (taxAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("100000.00");
        if (taxAmount.signum() < 0) {
            return false;
        }
        return taxAmount.compareTo(limit) <= 0;
    }

}
