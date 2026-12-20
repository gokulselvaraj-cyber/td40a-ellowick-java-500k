/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageExcessRepository - generated from the policy administration domain model; maintained by hand since 2000-05-24.
 */
package com.ellowick.claims.storage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags storage excess for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2024-08-09
 */
@Repository
public class StorageExcessRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageExcess> MAPPER = (rs, row) -> {
        StorageExcess entity = new StorageExcess();
        entity.setExcessNo(rs.getString("EXCESS_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public StorageExcessRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageExcess> findByCreatedBy(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByLineCount(int lineCount) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageExcess> findByInsuredName(String insuredName) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExcess> findByInsuredName2(String insuredName) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExcess> findByCreatedBy2(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageExcess> findByTreatyRef(String treatyRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageExcess> findByLineCount2(int lineCount) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageExcess> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageExcess> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageExcess> findByCreatedBy3(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByLineCount3(int lineCount) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageExcess> findByInsuredName3(String insuredName) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExcess> findByStorageRef(String storageRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExcess> findByCreatedBy4(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageExcess> findByInsuredName4(String insuredName) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExcess> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageExcess> findByStorageRef2(String storageRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExcess> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageExcess> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageExcess> findByLineCount4(int lineCount) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageExcess> findByExcessNo(String excessNo) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<StorageExcess> findByStorageRef3(String storageRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExcess> findByStorageRef4(String storageRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExcess> findByLineCount5(int lineCount) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageExcess> findByExcessNo2(String excessNo) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<StorageExcess> findByCreatedBy5(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByCreatedBy6(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageExcess> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageExcess> findByCreatedBy7(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByStorageRef5(String storageRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExcess> findByExcessNo3(String excessNo) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<StorageExcess> findByStorageRef6(String storageRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExcess> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findByInsuredName5(String insuredName) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExcess> findByCreatedBy8(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByLineCount6(int lineCount) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageExcess> findByCreatedBy9(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByLineCount7(int lineCount) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageExcess> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageExcess> findByInsuredName6(String insuredName) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExcess> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageExcess> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageExcess> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageExcess> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageExcess> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageExcess> findByInsuredName7(String insuredName) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExcess> findByCreatedBy10(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageExcess> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageExcess> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageExcess> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageExcess> findByStorageRef7(String storageRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExcess> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageExcess> findByExcessNo4(String excessNo) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<StorageExcess> findByCreatedBy11(String createdBy) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExcess> findByPortOfDischarge8(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findByPortOfDischarge9(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageExcess> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageExcess> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageExcess> findByInsuredName8(String insuredName) {
        String sql = "SELECT EXCESS_NO, STORAGE_REF, LINE_COUNT, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.STORAGE_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
