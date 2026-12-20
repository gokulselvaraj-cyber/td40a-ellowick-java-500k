/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerRouteRepository - generated from the policy administration domain model; maintained by hand since 1999-10-03.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates broker route when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1996-01-05
 */
@Repository
public class BrokerRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerRoute> MAPPER = (rs, row) -> {
        BrokerRoute entity = new BrokerRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public BrokerRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerRoute> findByLineCount(int lineCount) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRoute> findByContactEmail(String contactEmail) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerRoute> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRoute> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerRoute> findByCargoClass(String cargoClass) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerRoute> findByLineCount2(int lineCount) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRoute> findByRouteNo(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerRoute> findByRemarks(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRoute> findByPerilCode(String perilCode) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRoute> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerRoute> findByRemarks2(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRoute> findByRouteNo2(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findByRouteNo3(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findByLineCount3(int lineCount) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRoute> findByRemarks3(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findByRouteNo4(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerRoute> findByLineCount4(int lineCount) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRoute> findByVoyageRef(String voyageRef) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerRoute> findByPriority(int priority) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerRoute> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerRoute> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerRoute> findByRouteNo5(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerRoute> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRoute> findByCargoClass3(String cargoClass) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerRoute> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerRoute> findByRouteNo6(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findByRouteNo7(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerRoute> findByLineCount5(int lineCount) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRoute> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerRoute> findByCargoClass4(String cargoClass) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerRoute> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRoute> findByRemarks4(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findByPerilCode2(String perilCode) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRoute> findByPriority2(int priority) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerRoute> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRoute> findByCargoClass5(String cargoClass) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerRoute> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRoute> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRoute> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerRoute> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerRoute> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerRoute> findByPerilCode3(String perilCode) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRoute> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerRoute> findByPerilCode4(String perilCode) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRoute> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerRoute> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRoute> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRoute> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerRoute> findByRouteNo8(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findByRemarks5(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findByRouteNo9(String routeNo) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<BrokerRoute> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerRoute> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerRoute> findByPriority3(int priority) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerRoute> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerRoute> findByRemarks6(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findByRemarks7(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerRoute> findByRemarks8(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findByCargoClass6(String cargoClass) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerRoute> findByRemarks9(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRoute> findByRemarks10(String remarks) {
        String sql = "SELECT ROUTE_NO, BROKER_REF, LINE_COUNT, CARGO_CLASS, PORT_OF_DISCHARGE FROM ELW.BROKER_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
