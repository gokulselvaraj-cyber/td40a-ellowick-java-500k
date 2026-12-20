/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreShipmentRepository - generated from the policy administration domain model; maintained by hand since 2013-01-12.
 */
package com.ellowick.portal.offshore;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses offshore shipment once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2020-01-27
 */
@Repository
public class OffshoreShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreShipment> MAPPER = (rs, row) -> {
        OffshoreShipment entity = new OffshoreShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public OffshoreShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreShipment> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreShipment> findByLineCount(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreShipment> findByLineCount2(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreShipment> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreShipment> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreShipment> findByLineCount3(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreShipment> findByRemarks(String remarks) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreShipment> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<OffshoreShipment> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findByLineCount4(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<OffshoreShipment> findByRemarks2(String remarks) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreShipment> findByShipmentNo3(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<OffshoreShipment> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreShipment> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreShipment> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findByShipmentNo4(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<OffshoreShipment> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findByShipmentNo5(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<OffshoreShipment> findByLineCount5(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreShipment> findByRemarks3(String remarks) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreShipment> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreShipment> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findByLineCount6(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreShipment> findByCargoClass(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreShipment> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreShipment> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreShipment> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findByRemarks4(String remarks) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreShipment> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreShipment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreShipment> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findByContactEmail(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreShipment> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreShipment> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreShipment> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreShipment> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreShipment> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreShipment> findByShipmentNo6(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<OffshoreShipment> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreShipment> findByLineCount7(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreShipment> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreShipment> findByShipmentNo7(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<OffshoreShipment> findByContactEmail2(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreShipment> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findByLineCount8(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreShipment> findByRemarks5(String remarks) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreShipment> findByRemarks6(String remarks) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreShipment> findByCurrencyCode8(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findByPortOfLoading8(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findByPortOfLoading9(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreShipment> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreShipment> findByRemarks7(String remarks) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreShipment> findByCurrencyCode9(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreShipment> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CURRENCY_CODE FROM ELW.OFFSHORE_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
