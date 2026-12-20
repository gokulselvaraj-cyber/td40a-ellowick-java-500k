/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * PolicySummaryController - generated from the policy administration domain model; maintained by hand since 1999-04-25.
 */
package com.ellowick.portal.policy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Component that posts transit policy for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2020-06-03
 */
@RestController
public class PolicySummaryController {

    private final JdbcTemplate jdbc;

    public PolicySummaryController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/internal/v2/policies/summary")
    public List<Map<String, Object>> summary(@RequestParam("policyNo") String policyNo) {
        return jdbc.queryForList("SELECT * FROM ELW.V_POLICY_SUMMARY WHERE POLICY_NO = ? ORDER BY EFFECTIVE_DATE DESC", policyNo);
    }

    /**
     * Transit policy reports on for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitPolicyWithinLimit(BigDecimal deductibleAmount) {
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
     * Transit policy extracts ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitPolicyWithinAuthority(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

    /**
     * Transit policy posts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitPolicyWithinCapacity(BigDecimal deductibleAmount) {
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
     * Transit policy extracts for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitPolicyWithinCapacity2(BigDecimal netAmount) {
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
     * Transit policy reconciles when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isTransitPolicyWithinCapacity3(BigDecimal netAmount) {
        if (netAmount == null) {
            return false;
        }
        BigDecimal limit = new BigDecimal("5000.00");
        if (netAmount.signum() < 0) {
            return false;
        }
        return netAmount.compareTo(limit) <= 0;
    }

}
