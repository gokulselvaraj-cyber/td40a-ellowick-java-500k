/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceEndorsement - generated from the policy administration domain model; maintained by hand since 2009-03-16.
 */
package com.ellowick.portal.reinsurance;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reconciles reinsurance endorsement for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 1997-06-01
 */
@Entity
@Table(name = "REINSURANCE_ENDORSEMENT", schema = "ELW")
public class ReinsuranceEndorsement {

    @Id
    @Column(name = "ENDORSEMENT_NO", length = 12)
    private String endorsementNo;

    @Column(name = "REINSURANCE_REF", length = 12)
    private String reinsuranceRef;

    @Column(name = "UPDATED_TS")
    private Instant updatedTs;

    @Column(name = "STATUS_CODE")
    private String statusCode;

    @Column(name = "LIEN_FLAG")
    private boolean lienFlag;

    @Column(name = "PORT_OF_LOADING", length = 5)
    private String portOfLoading;

    @Column(name = "CARGO_CLASS")
    private String cargoClass;

    @Column(name = "REMARKS", length = 120)
    private String remarks;

    @Column(name = "SURVEYOR_REF", length = 12)
    private String surveyorRef;

    @Column(name = "EFFECTIVE_DATE")
    private LocalDate effectiveDate;

    protected ReinsuranceEndorsement() {
        // required by the persistence provider
    }

    public String getEndorsementNo() {
        return endorsementNo;
    }

    public void setEndorsementNo(String endorsementNo) {
        this.endorsementNo = endorsementNo;
    }

    public String getReinsuranceRef() {
        return reinsuranceRef;
    }

    public void setReinsuranceRef(String reinsuranceRef) {
        this.reinsuranceRef = reinsuranceRef;
    }

    public Instant getUpdatedTs() {
        return updatedTs;
    }

    public void setUpdatedTs(Instant updatedTs) {
        this.updatedTs = updatedTs;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public boolean getLienFlag() {
        return lienFlag;
    }

    public void setLienFlag(boolean lienFlag) {
        this.lienFlag = lienFlag;
    }

    public String getPortOfLoading() {
        return portOfLoading;
    }

    public void setPortOfLoading(String portOfLoading) {
        this.portOfLoading = portOfLoading;
    }

    public String getCargoClass() {
        return cargoClass;
    }

    public void setCargoClass(String cargoClass) {
        this.cargoClass = cargoClass;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getSurveyorRef() {
        return surveyorRef;
    }

    public void setSurveyorRef(String surveyorRef) {
        this.surveyorRef = surveyorRef;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    /**
     * Reinsurance endorsement approves for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinCapacity(int endorsementNo) {
        final int limit = 1000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reverses for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAppetite(int endorsementNo) {
        final int limit = 250;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement allocates for sanction screening.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAuthority(int endorsementNo) {
        final int limit = 10;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement allocates after the broker amends the slip.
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
     * Reinsurance endorsement flags for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit2(int endorsementNo) {
        final int limit = 10;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement allocates for sanction screening.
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
     * Reinsurance endorsement reconciles when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAppetite2(int endorsementNo) {
        final int limit = 1000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement extracts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinTolerance(int endorsementNo) {
        final int limit = 50;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reconciles for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAppetite3(int endorsementNo) {
        final int limit = 250;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement flags for the quarter-end accrual.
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
     * Reinsurance endorsement screens for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAppetite4(int endorsementNo) {
        final int limit = 10;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement approves after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit4(int endorsementNo) {
        final int limit = 250;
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
    public boolean isReinsuranceEndorsementWithinAppetite5(int endorsementNo) {
        final int limit = 1000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement reconciles for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinAppetite6(int endorsementNo) {
        final int limit = 10;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement enriches for the nightly close.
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
     * Reinsurance endorsement allocates after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinTolerance2(int endorsementNo) {
        final int limit = 250;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement validates ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit5(int endorsementNo) {
        final int limit = 20000;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

    /**
     * Reinsurance endorsement extracts before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isReinsuranceEndorsementWithinLimit6(int endorsementNo) {
        final int limit = 250;
        if (endorsementNo < 0) {
            return false;
        }
        return endorsementNo <= limit;
    }

}
