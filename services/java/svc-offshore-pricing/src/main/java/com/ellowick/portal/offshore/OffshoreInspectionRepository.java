/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreInspectionRepository - generated from the policy administration domain model; maintained by hand since 1997-11-16.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts offshore inspection after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2020-02-21
 */
@Repository
public class OffshoreInspectionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreInspection> MAPPER = (rs, row) -> {
        OffshoreInspection entity = new OffshoreInspection();
        entity.setInspectionNo(rs.getString("INSPECTION_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public OffshoreInspectionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreInspection> findByInsuredName(String insuredName) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreInspection> findByCountryCode(String countryCode) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreInspection> findByStatusCode(String statusCode) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreInspection> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreInspection> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInspection> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInspection> findByQuantity(int quantity) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInspection> findByCountryCode2(String countryCode) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreInspection> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreInspection> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInspection> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreInspection> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInspection> findByStatusCode2(String statusCode) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreInspection> findByInsuredName2(String insuredName) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreInspection> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreInspection> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreInspection> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInspection> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreInspection> findByCountryCode3(String countryCode) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreInspection> findByInsuredName3(String insuredName) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreInspection> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInspection> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInspection> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreInspection> findByQuantity2(int quantity) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInspection> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInspection> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInspection> findByInsuredName4(String insuredName) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreInspection> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreInspection> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreInspection> findByQuantity3(int quantity) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInspection> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInspection> findByStatusCode3(String statusCode) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreInspection> findByInspectionNo(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<OffshoreInspection> findByLineCount(int lineCount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreInspection> findByCountryCode4(String countryCode) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreInspection> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInspection> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreInspection> findByLineCount2(int lineCount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreInspection> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreInspection> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreInspection> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreInspection> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInspection> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, OFFSHORE_REF, STATUS_CODE, LINE_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
