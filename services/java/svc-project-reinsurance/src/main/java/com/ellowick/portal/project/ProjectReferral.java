/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectReferral - generated from the policy administration domain model; maintained by hand since 1998-04-18.
 */
package com.ellowick.portal.project;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reports on project referral for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2012-11-23
 */
@Entity
@Table(name = "PROJECT_REFERRAL", schema = "ELW")
public class ProjectReferral {

    @Id
    @Column(name = "REFERRAL_NO", length = 12)
    private String referralNo;

    @Column(name = "PROJECT_REF", length = 16)
    private String projectRef;

    @Column(name = "SURVEYOR_REF", length = 12)
    private String surveyorRef;

    @Column(name = "TREATY_REF", length = 12)
    private String treatyRef;

    @Column(name = "PORT_OF_LOADING", length = 5)
    private String portOfLoading;

    @Column(name = "CREATED_BY", length = 12)
    private String createdBy;

    @Column(name = "LIEN_FLAG")
    private boolean lienFlag;

    @Column(name = "BROKER_REF", length = 14)
    private String brokerRef;

    @Column(name = "CREATED_TS")
    private Instant createdTs;

    protected ProjectReferral() {
        // required by the persistence provider
    }

    public String getReferralNo() {
        return referralNo;
    }

    public void setReferralNo(String referralNo) {
        this.referralNo = referralNo;
    }

    public String getProjectRef() {
        return projectRef;
    }

    public void setProjectRef(String projectRef) {
        this.projectRef = projectRef;
    }

    public String getSurveyorRef() {
        return surveyorRef;
    }

    public void setSurveyorRef(String surveyorRef) {
        this.surveyorRef = surveyorRef;
    }

    public String getTreatyRef() {
        return treatyRef;
    }

    public void setTreatyRef(String treatyRef) {
        this.treatyRef = treatyRef;
    }

    public String getPortOfLoading() {
        return portOfLoading;
    }

    public void setPortOfLoading(String portOfLoading) {
        this.portOfLoading = portOfLoading;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public boolean getLienFlag() {
        return lienFlag;
    }

    public void setLienFlag(boolean lienFlag) {
        this.lienFlag = lienFlag;
    }

    public String getBrokerRef() {
        return brokerRef;
    }

    public void setBrokerRef(String brokerRef) {
        this.brokerRef = brokerRef;
    }

    public Instant getCreatedTs() {
        return createdTs;
    }

    public void setCreatedTs(Instant createdTs) {
        this.createdTs = createdTs;
    }

    /**
     * Project referral allocates for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinCapacity(int referralNo) {
        final int limit = 20000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral validates for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite(int referralNo) {
        final int limit = 20000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral approves so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAuthority(int referralNo) {
        final int limit = 1000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral extracts after the broker amends the slip.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAuthority2(int referralNo) {
        final int limit = 1000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral reverses once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinLimit(int referralNo) {
        final int limit = 20000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral flags before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite2(int referralNo) {
        final int limit = 20000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral reconciles ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinTolerance(int referralNo) {
        final int limit = 50;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral enriches for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAuthority3(int referralNo) {
        final int limit = 50;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral loads when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite3(int referralNo) {
        final int limit = 1000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral posts ahead of the audit cut-off.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite4(int referralNo) {
        final int limit = 50;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral enriches for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAuthority4(int referralNo) {
        final int limit = 250;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral validates for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinLimit2(int referralNo) {
        final int limit = 20000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral re-rates before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite5(int referralNo) {
        final int limit = 50;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral posts for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite6(int referralNo) {
        final int limit = 1000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral loads for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinLimit3(int referralNo) {
        final int limit = 1000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

}
