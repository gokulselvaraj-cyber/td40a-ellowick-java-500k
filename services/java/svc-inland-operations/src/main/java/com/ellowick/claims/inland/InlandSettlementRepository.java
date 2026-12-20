/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandSettlementRepository - generated from the policy administration domain model; maintained by hand since 2006-03-20.
 */
package com.ellowick.claims.inland;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads inland settlement for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2010-07-26
 */
@Repository
public class InlandSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandSettlement> MAPPER = (rs, row) -> {
        InlandSettlement entity = new InlandSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public InlandSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandSettlement> findByContainerCount(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandSettlement> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSettlement> findByCreatedBy(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<InlandSettlement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandSettlement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findBySettlementNo2(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<InlandSettlement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSettlement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findByContainerCount2(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandSettlement> findByInlandRef(String inlandRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSettlement> findByInlandRef2(String inlandRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSettlement> findByPriority(int priority) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandSettlement> findByCreatedBy2(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandSettlement> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSettlement> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findBySettlementNo3(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<InlandSettlement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandSettlement> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSettlement> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findBySettlementNo4(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<InlandSettlement> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSettlement> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findByPriority2(int priority) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandSettlement> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSettlement> findByCreatedBy3(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandSettlement> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSettlement> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByInlandRef3(String inlandRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSettlement> findByContainerCount3(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandSettlement> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByInlandRef4(String inlandRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSettlement> findBySettlementNo5(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<InlandSettlement> findByContainerCount4(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandSettlement> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSettlement> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandSettlement> findByInlandRef5(String inlandRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSettlement> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSettlement> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSettlement> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandSettlement> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSettlement> findByCancelledFlag9(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSettlement> findByInlandRef6(String inlandRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSettlement> findByContainerCount5(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandSettlement> findByCreatedBy4(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandSettlement> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSettlement> findByContainerCount6(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandSettlement> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSettlement> findByCreatedBy5(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandSettlement> findByInlandRef7(String inlandRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSettlement> findByContainerCount7(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandSettlement> findByPriority3(int priority) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandSettlement> findByEffectiveDate9(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByEffectiveDate10(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByEffectiveDate11(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByEffectiveDate12(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandSettlement> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandSettlement> findByInlandRef8(String inlandRef) {
        String sql = "SELECT SETTLEMENT_NO, INLAND_REF, CANCELLED_FLAG, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.INLAND_SETTLEMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

}
