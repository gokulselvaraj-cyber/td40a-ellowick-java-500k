/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectReferralDto - generated from the policy administration domain model; maintained by hand since 1998-09-07.
 */
package com.ellowick.portal.project;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that loads project referral for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1996-10-01
 */
public class ProjectReferralDto {

    private String referralNo;
    private String projectRef;
    private String surveyorRef;
    private String treatyRef;
    private String portOfLoading;
    private String createdBy;
    private boolean lienFlag;
    private String brokerRef;
    private Instant createdTs;

    public String getReferralNo() { return referralNo; }
    public void setReferralNo(String v) { this.referralNo = v; }

    public String getProjectRef() { return projectRef; }
    public void setProjectRef(String v) { this.projectRef = v; }

    public String getSurveyorRef() { return surveyorRef; }
    public void setSurveyorRef(String v) { this.surveyorRef = v; }

    public String getTreatyRef() { return treatyRef; }
    public void setTreatyRef(String v) { this.treatyRef = v; }

    public String getPortOfLoading() { return portOfLoading; }
    public void setPortOfLoading(String v) { this.portOfLoading = v; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String v) { this.createdBy = v; }

    public boolean getLienFlag() { return lienFlag; }
    public void setLienFlag(boolean v) { this.lienFlag = v; }

    public String getBrokerRef() { return brokerRef; }
    public void setBrokerRef(String v) { this.brokerRef = v; }

    public Instant getCreatedTs() { return createdTs; }
    public void setCreatedTs(Instant v) { this.createdTs = v; }

    /**
     * Project referral flags so finance can reconcile.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinTolerance(int referralNo) {
        final int limit = 10;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral reverses for the monthly bordereau.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinLimit(int referralNo) {
        final int limit = 250;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral allocates once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinTolerance2(int referralNo) {
        final int limit = 20000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral enriches for the quarter-end accrual.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAuthority(int referralNo) {
        final int limit = 10;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral flags once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite(int referralNo) {
        final int limit = 250;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral approves when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite2(int referralNo) {
        final int limit = 250;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral enriches once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinTolerance3(int referralNo) {
        final int limit = 250;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral allocates before it reaches the ledger.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite3(int referralNo) {
        final int limit = 10;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral approves when the surveyor report arrives.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinCapacity(int referralNo) {
        final int limit = 250;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral archives when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite4(int referralNo) {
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
    public boolean isProjectReferralWithinAppetite5(int referralNo) {
        final int limit = 1000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral posts once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAuthority2(int referralNo) {
        final int limit = 20000;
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
    public boolean isProjectReferralWithinLimit2(int referralNo) {
        final int limit = 50;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral flags for the claims handler queue.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinTolerance4(int referralNo) {
        final int limit = 1000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral re-rates for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinLimit3(int referralNo) {
        final int limit = 50;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral screens once the treaty year rolls over.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinLimit4(int referralNo) {
        final int limit = 20000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral approves when the vessel changes flag.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite6(int referralNo) {
        final int limit = 20000;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

    /**
     * Project referral approves for the nightly close.
     *
     * Threshold comes from the underwriting authority matrix.
     */
    public boolean isProjectReferralWithinAppetite7(int referralNo) {
        final int limit = 10;
        if (referralNo < 0) {
            return false;
        }
        return referralNo <= limit;
    }

}
