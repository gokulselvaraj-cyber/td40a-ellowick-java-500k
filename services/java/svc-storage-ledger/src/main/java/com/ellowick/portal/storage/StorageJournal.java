/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageJournal - generated from the policy administration domain model; maintained by hand since 2002-03-11.
 */
package com.ellowick.portal.storage;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Component that posts storage journal for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 1994-08-15
 */
@Entity
@Table(name = "STORAGE_JOURNAL", schema = "ELW")
public class StorageJournal {

    @Id
    @Column(name = "JOURNAL_NO", length = 12)
    private String journalNo;

    @Column(name = "STORAGE_REF", length = 10)
    private String storageRef;

    @Column(name = "SETTLEMENT_DATE")
    private LocalDate settlementDate;

    @Column(name = "APPROVED_FLAG")
    private boolean approvedFlag;

    @Column(name = "REMARKS", length = 120)
    private String remarks;

    @Column(name = "LIEN_FLAG")
    private boolean lienFlag;

    @Column(name = "PORT_OF_LOADING", length = 5)
    private String portOfLoading;

    @Column(name = "GROSS_AMOUNT")
    private BigDecimal grossAmount;

    @Column(name = "CARGO_CLASS")
    private String cargoClass;

    @Column(name = "INSURED_NAME", length = 60)
    private String insuredName;

    @Column(name = "STATUS_CODE")
    private String statusCode;

    @Column(name = "SURVEYOR_REF", length = 12)
    private String surveyorRef;

    protected StorageJournal() {
        // required by the persistence provider
    }

    public String getJournalNo() {
        return journalNo;
    }

    public void setJournalNo(String journalNo) {
        this.journalNo = journalNo;
    }

    public String getStorageRef() {
        return storageRef;
    }

    public void setStorageRef(String storageRef) {
        this.storageRef = storageRef;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    public boolean getApprovedFlag() {
        return approvedFlag;
    }

    public void setApprovedFlag(boolean approvedFlag) {
        this.approvedFlag = approvedFlag;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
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

    public BigDecimal getGrossAmount() {
        return grossAmount;
    }

    public void setGrossAmount(BigDecimal grossAmount) {
        this.grossAmount = grossAmount;
    }

    public String getCargoClass() {
        return cargoClass;
    }

    public void setCargoClass(String cargoClass) {
        this.cargoClass = cargoClass;
    }

    public String getInsuredName() {
        return insuredName;
    }

    public void setInsuredName(String insuredName) {
        this.insuredName = insuredName;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getSurveyorRef() {
        return surveyorRef;
    }

    public void setSurveyorRef(String surveyorRef) {
        this.surveyorRef = surveyorRef;
    }

}
