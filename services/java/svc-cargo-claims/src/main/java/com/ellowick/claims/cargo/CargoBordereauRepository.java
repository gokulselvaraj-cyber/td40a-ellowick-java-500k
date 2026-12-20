/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoBordereauRepository - generated from the policy administration domain model; maintained by hand since 1994-02-25.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles cargo bordereau for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2007-08-11
 */
@Repository
public class CargoBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoBordereau> MAPPER = (rs, row) -> {
        CargoBordereau entity = new CargoBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public CargoBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoBordereau> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<CargoBordereau> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoBordereau> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoBordereau> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoBordereau> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoBordereau> findByCreatedBy(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoBordereau> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoBordereau> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoBordereau> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoBordereau> findByCargoRef(String cargoRef) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoBordereau> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoBordereau> findByCreatedBy2(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoBordereau> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByCreatedBy3(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoBordereau> findByCreatedBy4(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoBordereau> findByStatusCode(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoBordereau> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoBordereau> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoBordereau> findByCreatedBy5(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoBordereau> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoBordereau> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoBordereau> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoBordereau> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoBordereau> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoBordereau> findByStatusCode2(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoBordereau> findByBordereauNo2(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<CargoBordereau> findByInsuredName(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoBordereau> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByStatusCode3(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoBordereau> findByCreatedBy6(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoBordereau> findByBordereauNo3(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<CargoBordereau> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoBordereau> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoBordereau> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoBordereau> findByStatusCode4(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoBordereau> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoBordereau> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoBordereau> findByGrossWeightKg7(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoBordereau> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoBordereau> findByBordereauNo4(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<CargoBordereau> findByCreatedBy7(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoBordereau> findByGrossWeightKg8(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoBordereau> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoBordereau> findByCargoRef2(String cargoRef) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoBordereau> findByBordereauNo5(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<CargoBordereau> findByStatusCode5(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoBordereau> findByUpdatedTs9(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoBordereau> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoBordereau> findByStatusCode6(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoBordereau> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoBordereau> findByBordereauNo6(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, STATUS_CODE, CREATED_BY FROM ELW.CARGO_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

}
