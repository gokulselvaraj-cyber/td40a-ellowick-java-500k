/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreContainerRepository - generated from the policy administration domain model; maintained by hand since 2014-01-08.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives offshore container ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 1996-09-15
 */
@Repository
public class OffshoreContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreContainer> MAPPER = (rs, row) -> {
        OffshoreContainer entity = new OffshoreContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public OffshoreContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreContainer> findByRemarks(String remarks) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreContainer> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreContainer> findByContactEmail(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreContainer> findByStatusCode(String statusCode) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreContainer> findByRemarks2(String remarks) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreContainer> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreContainer> findByStatusCode2(String statusCode) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreContainer> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreContainer> findByVesselName(String vesselName) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreContainer> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreContainer> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreContainer> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreContainer> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreContainer> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreContainer> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreContainer> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreContainer> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<OffshoreContainer> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreContainer> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreContainer> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreContainer> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreContainer> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreContainer> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreContainer> findByStatusCode3(String statusCode) {
        String sql = "SELECT CONTAINER_NO, OFFSHORE_REF, RESERVE_AMOUNT, STATUS_CODE, REMARKS FROM ELW.OFFSHORE_CONTAINER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

}
