/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreInstalmentRepository - generated from the policy administration domain model; maintained by hand since 2008-12-13.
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
 * Component that reconciles offshore instalment for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2006-01-20
 */
@Repository
public class OffshoreInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreInstalment> MAPPER = (rs, row) -> {
        OffshoreInstalment entity = new OffshoreInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public OffshoreInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreInstalment> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreInstalment> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreInstalment> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInstalment> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreInstalment> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInstalment> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreInstalment> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<OffshoreInstalment> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreInstalment> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInstalment> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInstalment> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreInstalment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreInstalment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreInstalment> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreInstalment> findByQuantity(int quantity) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInstalment> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInstalment> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInstalment> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreInstalment> findByInsuredName(String insuredName) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<OffshoreInstalment> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreInstalment> findByQuantity2(int quantity) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInstalment> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreInstalment> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreInstalment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreInstalment> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<OffshoreInstalment> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreInstalment> findByQuantity3(int quantity) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInstalment> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreInstalment> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByQuantity4(int quantity) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInstalment> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreInstalment> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByInstalmentNo4(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<OffshoreInstalment> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreInstalment> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreInstalment> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInstalment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreInstalment> findByQuantity5(int quantity) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInstalment> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreInstalment> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreInstalment> findByInsuredName2(String insuredName) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreInstalment> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreInstalment> findByInstalmentNo5(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<OffshoreInstalment> findByContactEmail3(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreInstalment> findByOffshoreRef7(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByQuantity6(int quantity) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInstalment> findByInsuredName3(String insuredName) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreInstalment> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInstalment> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreInstalment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreInstalment> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreInstalment> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreInstalment> findByOffshoreRef8(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreInstalment> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreInstalment> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreInstalment> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreInstalment> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreInstalment> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreInstalment> findByQuantity7(int quantity) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreInstalment> findByOffshoreRef9(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInstalment> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInstalment> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreInstalment> findByOffshoreRef10(String offshoreRef) {
        String sql = "SELECT INSTALMENT_NO, OFFSHORE_REF, INSURED_NAME, UPDATED_TS, CREATED_TS FROM ELW.OFFSHORE_INSTALMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

}
