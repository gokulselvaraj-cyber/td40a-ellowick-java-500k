/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerSettlementRepository - generated from the policy administration domain model; maintained by hand since 2018-09-27.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses broker settlement once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1997-02-26
 */
@Repository
public class BrokerSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerSettlement> MAPPER = (rs, row) -> {
        BrokerSettlement entity = new BrokerSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public BrokerSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerSettlement> findByPerilCode(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSettlement> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerSettlement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSettlement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSettlement> findByQuantity(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerSettlement> findByQuantity2(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerSettlement> findByRemarks(String remarks) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerSettlement> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerSettlement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerSettlement> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerSettlement> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerSettlement> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerSettlement> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerSettlement> findByQuantity3(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerSettlement> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSettlement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerSettlement> findByPerilCode2(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSettlement> findByPerilCode3(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSettlement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerSettlement> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerSettlement> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerSettlement> findByQuantity4(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerSettlement> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<BrokerSettlement> findByPerilCode4(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSettlement> findByQuantity5(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerSettlement> findByRemarks2(String remarks) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerSettlement> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSettlement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerSettlement> findByQuantity6(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerSettlement> findByPerilCode5(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSettlement> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerSettlement> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerSettlement> findByRemarks3(String remarks) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerSettlement> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSettlement> findBySettlementNo2(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<BrokerSettlement> findByPerilCode6(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, BROKER_REF, PERIL_CODE, QUANTITY, RESERVE_AMOUNT FROM ELW.BROKER_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
