/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerClauseRepository - generated from the policy administration domain model; maintained by hand since 1998-02-14.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves broker clause when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2003-05-18
 */
@Repository
public class BrokerClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerClause> MAPPER = (rs, row) -> {
        BrokerClause entity = new BrokerClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public BrokerClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerClause> findByQuantity(int quantity) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerClause> findByInsuredName(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByCargoClass(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerClause> findByInsuredName2(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerClause> findByCountryCode(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByStatusCode(String statusCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClause> findByInsuredName3(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerClause> findByStatusCode2(String statusCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClause> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerClause> findByInsuredName4(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByCountryCode2(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByPriority(int priority) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClause> findByClauseNo(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<BrokerClause> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerClause> findByCountryCode3(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByCountryCode4(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerClause> findByClauseNo2(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<BrokerClause> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerClause> findByCargoClass4(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerClause> findByLineCount(int lineCount) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerClause> findByQuantity2(int quantity) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerClause> findByInsuredName5(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByCargoClass5(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerClause> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerClause> findByPriority2(int priority) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClause> findByCargoClass6(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerClause> findByLineCount2(int lineCount) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerClause> findByClauseNo3(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<BrokerClause> findByCargoClass7(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerClause> findByCountryCode5(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByQuantity3(int quantity) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerClause> findByCargoClass8(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerClause> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerClause> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerClause> findByCountryCode6(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerClause> findByCountryCode7(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerClause> findByStatusCode3(String statusCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClause> findByQuantity4(int quantity) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerClause> findByPriority3(int priority) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClause> findByCountryCode8(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerClause> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerClause> findByPriority4(int priority) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClause> findByClauseNo4(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<BrokerClause> findByQuantity5(int quantity) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerClause> findByCountryCode9(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerClause> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerClause> findByClauseNo5(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<BrokerClause> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerClause> findByInsuredName6(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerClause> findByInsuredName7(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByInsuredName8(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByCountryCode10(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByPriority5(int priority) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClause> findByCountryCode11(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerClause> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerClause> findByInsuredName9(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerClause> findByInsuredName10(String insuredName) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerClause> findByQuantity6(int quantity) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerClause> findByCountryCode12(String countryCode) {
        String sql = "SELECT CLAUSE_NO, BROKER_REF, PRIORITY, INSURED_NAME, QUANTITY FROM ELW.BROKER_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
