/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitBordereauRepository - generated from the policy administration domain model; maintained by hand since 2011-11-27.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts transit bordereau when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2006-04-09
 */
@Repository
public class TransitBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitBordereau> MAPPER = (rs, row) -> {
        TransitBordereau entity = new TransitBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public TransitBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitBordereau> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitBordereau> findByTreatyRef(String treatyRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitBordereau> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitBordereau> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitBordereau> findByBrokerRef(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitBordereau> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitBordereau> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitBordereau> findByTransitRef(String transitRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitBordereau> findByTransitRef2(String transitRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitBordereau> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitBordereau> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<TransitBordereau> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitBordereau> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitBordereau> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitBordereau> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitBordereau> findByTransitRef3(String transitRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitBordereau> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitBordereau> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitBordereau> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitBordereau> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitBordereau> findByRemarks(String remarks) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitBordereau> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitBordereau> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitBordereau> findByRemarks2(String remarks) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitBordereau> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitBordereau> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitBordereau> findByRemarks3(String remarks) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitBordereau> findByRemarks4(String remarks) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitBordereau> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitBordereau> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitBordereau> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitBordereau> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitBordereau> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitBordereau> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, TRANSIT_REF, TREATY_REF, REMARKS, RESERVE_AMOUNT FROM ELW.TRANSIT_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
