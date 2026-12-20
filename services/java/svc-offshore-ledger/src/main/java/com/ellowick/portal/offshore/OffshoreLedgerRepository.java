/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreLedgerRepository - generated from the policy administration domain model; maintained by hand since 2016-11-20.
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
 * Component that loads offshore ledger when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2015-03-20
 */
@Repository
public class OffshoreLedgerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreLedger> MAPPER = (rs, row) -> {
        OffshoreLedger entity = new OffshoreLedger();
        entity.setLedgerNo(rs.getString("LEDGER_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public OffshoreLedgerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreLedger> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByPriority(int priority) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreLedger> findByInsuredName(String insuredName) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreLedger> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLedger> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreLedger> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLedger> findByLedgerNo(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<OffshoreLedger> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreLedger> findByLedgerNo2(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<OffshoreLedger> findByInsuredName2(String insuredName) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreLedger> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLedger> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLedger> findByCargoClass(String cargoClass) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreLedger> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLedger> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreLedger> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByCargoClass2(String cargoClass) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreLedger> findByCargoClass3(String cargoClass) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreLedger> findByCargoClass4(String cargoClass) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreLedger> findByContainerCount(int containerCount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreLedger> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLedger> findByContainerCount2(int containerCount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreLedger> findByLedgerNo3(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<OffshoreLedger> findByLedgerNo4(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<OffshoreLedger> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreLedger> findByContainerCount3(int containerCount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreLedger> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreLedger> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreLedger> findByPriority2(int priority) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreLedger> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLedger> findByContainerCount4(int containerCount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreLedger> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLedger> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreLedger> findByCargoClass5(String cargoClass) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreLedger> findByInsuredName3(String insuredName) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreLedger> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLedger> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLedger> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLedger> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLedger> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByCargoClass6(String cargoClass) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreLedger> findByCargoClass7(String cargoClass) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreLedger> findByLedgerNo5(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<OffshoreLedger> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLedger> findByContainerCount5(int containerCount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreLedger> findByBrokerRef9(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLedger> findByContainerCount6(int containerCount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreLedger> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLedger> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLedger> findByBrokerRef10(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByBrokerRef11(String brokerRef) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLedger> findByPriority3(int priority) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreLedger> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLedger> findByLedgerNo6(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<OffshoreLedger> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT LEDGER_NO, OFFSHORE_REF, LIEN_FLAG, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.OFFSHORE_LEDGER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
