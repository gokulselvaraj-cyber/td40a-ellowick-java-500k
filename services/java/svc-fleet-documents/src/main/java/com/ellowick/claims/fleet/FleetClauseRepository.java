/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetClauseRepository - generated from the policy administration domain model; maintained by hand since 2005-09-13.
 */
package com.ellowick.claims.fleet;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads fleet clause when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2018-03-20
 */
@Repository
public class FleetClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetClause> MAPPER = (rs, row) -> {
        FleetClause entity = new FleetClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public FleetClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetClause> findByLineCount(int lineCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClause> findByClauseNo(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<FleetClause> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetClause> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetClause> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetClause> findByContainerCount(int containerCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClause> findByFleetRef(String fleetRef) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetClause> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetClause> findByVesselName(String vesselName) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetClause> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetClause> findByLineCount2(int lineCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClause> findByFleetRef2(String fleetRef) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetClause> findByClauseNo2(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<FleetClause> findByContainerCount2(int containerCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClause> findByStatusCode(String statusCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetClause> findByInsuredName(String insuredName) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetClause> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetClause> findByStatusCode2(String statusCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetClause> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetClause> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetClause> findByContainerCount3(int containerCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClause> findByFleetRef3(String fleetRef) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetClause> findByQuantity(int quantity) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetClause> findByLineCount3(int lineCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClause> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetClause> findByClauseNo3(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<FleetClause> findByQuantity2(int quantity) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetClause> findByContainerCount4(int containerCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClause> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetClause> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetClause> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetClause> findByQuantity3(int quantity) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetClause> findByStatusCode3(String statusCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetClause> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetClause> findByFleetRef4(String fleetRef) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetClause> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetClause> findByQuantity4(int quantity) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetClause> findByInsuredName2(String insuredName) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetClause> findByLineCount4(int lineCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClause> findByFleetRef5(String fleetRef) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetClause> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetClause> findByLineCount5(int lineCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClause> findByStatusCode4(String statusCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetClause> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetClause> findByFleetRef6(String fleetRef) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetClause> findByStatusCode5(String statusCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetClause> findByStatusCode6(String statusCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetClause> findByClauseNo4(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<FleetClause> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetClause> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetClause> findByContainerCount5(int containerCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClause> findByLineCount6(int lineCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClause> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetClause> findByStatusCode7(String statusCode) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetClause> findByClauseNo5(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<FleetClause> findByVesselName2(String vesselName) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetClause> findByLineCount7(int lineCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClause> findByContainerCount6(int containerCount) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClause> findByQuantity5(int quantity) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetClause> findByVesselName3(String vesselName) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetClause> findByQuantity6(int quantity) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetClause> findByInsuredName3(String insuredName) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetClause> findByQuantity7(int quantity) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetClause> findByQuantity8(int quantity) {
        String sql = "SELECT CLAUSE_NO, FLEET_REF, CURRENCY_CODE, INSURED_NAME, QUANTITY FROM ELW.FLEET_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
