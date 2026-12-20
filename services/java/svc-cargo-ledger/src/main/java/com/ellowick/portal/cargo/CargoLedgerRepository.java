/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoLedgerRepository - generated from the policy administration domain model; maintained by hand since 2025-08-06.
 */
package com.ellowick.portal.cargo;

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
 * Component that reports on cargo ledger for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2016-11-23
 */
@Repository
public class CargoLedgerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoLedger> MAPPER = (rs, row) -> {
        CargoLedger entity = new CargoLedger();
        entity.setLedgerNo(rs.getString("LEDGER_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public CargoLedgerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoLedger> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoLedger> findByContactEmail(String contactEmail) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLedger> findByLedgerNo(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<CargoLedger> findByRemarks(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoLedger> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoLedger> findByRemarks2(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoLedger> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoLedger> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoLedger> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoLedger> findByCargoRef(String cargoRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLedger> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoLedger> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoLedger> findByLedgerNo2(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<CargoLedger> findByCargoRef2(String cargoRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLedger> findByLineCount(int lineCount) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLedger> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoLedger> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoLedger> findByTreatyRef(String treatyRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoLedger> findByRemarks3(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoLedger> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoLedger> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoLedger> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoLedger> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoLedger> findByStatusCode(String statusCode) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoLedger> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoLedger> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoLedger> findByLineCount2(int lineCount) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLedger> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoLedger> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoLedger> findByRemarks4(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoLedger> findByLineCount3(int lineCount) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLedger> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoLedger> findByLedgerNo3(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<CargoLedger> findByRemarks5(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoLedger> findByLineCount4(int lineCount) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLedger> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoLedger> findByStatusCode2(String statusCode) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoLedger> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoLedger> findByContactEmail2(String contactEmail) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLedger> findByLineCount5(int lineCount) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLedger> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoLedger> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoLedger> findByCargoRef3(String cargoRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLedger> findByRemarks6(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoLedger> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoLedger> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoLedger> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoLedger> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoLedger> findByLedgerNo4(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<CargoLedger> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoLedger> findByCargoClass(String cargoClass) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoLedger> findByStatusCode3(String statusCode) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoLedger> findByLineCount6(int lineCount) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLedger> findByContactEmail3(String contactEmail) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLedger> findByRemarks7(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoLedger> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoLedger> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoLedger> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoLedger> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoLedger> findByRemarks8(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoLedger> findByCargoClass2(String cargoClass) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoLedger> findByCargoRef4(String cargoRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLedger> findByContactEmail4(String contactEmail) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLedger> findByCargoRef5(String cargoRef) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLedger> findByPortOfDischarge8(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoLedger> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoLedger> findByLineCount7(int lineCount) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLedger> findByContactEmail5(String contactEmail) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLedger> findByRemarks9(String remarks) {
        String sql = "SELECT LEDGER_NO, CARGO_REF, REMARKS, CREATED_TS, PORT_OF_DISCHARGE FROM ELW.CARGO_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
