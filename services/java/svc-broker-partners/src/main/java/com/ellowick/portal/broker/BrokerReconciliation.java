/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerReconciliation - generated from the policy administration domain model; maintained by hand since 2003-03-01.
 */
package com.ellowick.portal.broker;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that reports on broker reconciliation so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1995-10-03
 */
@Entity
@Table(name = "BROKER_RECONCILIATION", schema = "ELW")
public class BrokerReconciliation {

    @Id
    @Column(name = "RECONCILIATION_NO", length = 12)
    private String reconciliationNo;

    @Column(name = "BROKER_REF", length = 10)
    private String brokerRef;

    @Column(name = "LIEN_FLAG")
    private boolean lienFlag;

    @Column(name = "CANCELLED_FLAG")
    private boolean cancelledFlag;

    @Column(name = "SURVEYOR_REF", length = 12)
    private String surveyorRef;

    @Column(name = "PORT_OF_DISCHARGE", length = 5)
    private String portOfDischarge;

    @Column(name = "RATE_PCT")
    private BigDecimal ratePct;

    @Column(name = "UPDATED_TS")
    private Instant updatedTs;

    @Column(name = "VOYAGE_REF", length = 16)
    private String voyageRef;

    protected BrokerReconciliation() {
        // required by the persistence provider
    }

    public String getReconciliationNo() {
        return reconciliationNo;
    }

    public void setReconciliationNo(String reconciliationNo) {
        this.reconciliationNo = reconciliationNo;
    }

    public String getBrokerRef() {
        return brokerRef;
    }

    public void setBrokerRef(String brokerRef) {
        this.brokerRef = brokerRef;
    }

    public boolean getLienFlag() {
        return lienFlag;
    }

    public void setLienFlag(boolean lienFlag) {
        this.lienFlag = lienFlag;
    }

    public boolean getCancelledFlag() {
        return cancelledFlag;
    }

    public void setCancelledFlag(boolean cancelledFlag) {
        this.cancelledFlag = cancelledFlag;
    }

    public String getSurveyorRef() {
        return surveyorRef;
    }

    public void setSurveyorRef(String surveyorRef) {
        this.surveyorRef = surveyorRef;
    }

    public String getPortOfDischarge() {
        return portOfDischarge;
    }

    public void setPortOfDischarge(String portOfDischarge) {
        this.portOfDischarge = portOfDischarge;
    }

    public BigDecimal getRatePct() {
        return ratePct;
    }

    public void setRatePct(BigDecimal ratePct) {
        this.ratePct = ratePct;
    }

    public Instant getUpdatedTs() {
        return updatedTs;
    }

    public void setUpdatedTs(Instant updatedTs) {
        this.updatedTs = updatedTs;
    }

    public String getVoyageRef() {
        return voyageRef;
    }

    public void setVoyageRef(String voyageRef) {
        this.voyageRef = voyageRef;
    }

}
