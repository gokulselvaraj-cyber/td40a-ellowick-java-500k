/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityContainerRepository - generated from the policy administration domain model; maintained by hand since 1997-06-17.
 */
package com.ellowick.portal.liability;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches liability container for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 1998-07-21
 */
@Repository
public class LiabilityContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityContainer> MAPPER = (rs, row) -> {
        LiabilityContainer entity = new LiabilityContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public LiabilityContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityContainer> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityContainer> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<LiabilityContainer> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityContainer> findByInsuredName(String insuredName) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityContainer> findByRemarks(String remarks) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityContainer> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityContainer> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityContainer> findByPerilCode(String perilCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityContainer> findByInsuredName2(String insuredName) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityContainer> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityContainer> findByPerilCode2(String perilCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityContainer> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityContainer> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityContainer> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityContainer> findByStatusCode(String statusCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityContainer> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityContainer> findByContainerNo2(String containerNo) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<LiabilityContainer> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityContainer> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityContainer> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityContainer> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityContainer> findByStatusCode2(String statusCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityContainer> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityContainer> findByStatusCode3(String statusCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityContainer> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityContainer> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityContainer> findByPerilCode3(String perilCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityContainer> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityContainer> findByPerilCode4(String perilCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityContainer> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityContainer> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityContainer> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityContainer> findByContainerNo3(String containerNo) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<LiabilityContainer> findByStatusCode4(String statusCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityContainer> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityContainer> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityContainer> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityContainer> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityContainer> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityContainer> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, LIABILITY_REF, INSURED_NAME, LIEN_FLAG, REMARKS FROM ELW.LIABILITY_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
