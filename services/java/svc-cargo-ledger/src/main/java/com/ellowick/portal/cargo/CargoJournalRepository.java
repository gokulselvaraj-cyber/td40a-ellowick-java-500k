/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoJournalRepository - generated from the policy administration domain model; maintained by hand since 1998-06-06.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens cargo journal for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2004-09-24
 */
@Repository
public class CargoJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoJournal> MAPPER = (rs, row) -> {
        CargoJournal entity = new CargoJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public CargoJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoJournal> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoJournal> findByVesselName(String vesselName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoJournal> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoJournal> findByTreatyRef(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoJournal> findByCargoClass(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByInsuredName(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoJournal> findByCargoClass2(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByCargoClass3(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByInsuredName2(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByInsuredName3(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByInsuredName4(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByCargoClass4(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByVesselName2(String vesselName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoJournal> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoJournal> findByVesselName3(String vesselName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoJournal> findByVesselName4(String vesselName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoJournal> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoJournal> findByInsuredName5(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoJournal> findByJournalNo(String journalNo) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<CargoJournal> findByInsuredName6(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByInsuredName7(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByJournalNo2(String journalNo) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<CargoJournal> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoJournal> findByJournalNo3(String journalNo) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<CargoJournal> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoJournal> findByInsuredName8(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoJournal> findByCargoRef(String cargoRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoJournal> findByCargoClass5(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByInsuredName9(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoJournal> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoJournal> findByCargoClass6(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByCargoRef2(String cargoRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoJournal> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoJournal> findByJournalNo4(String journalNo) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<CargoJournal> findByCargoClass7(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByVesselName5(String vesselName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoJournal> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoJournal> findByCargoRef3(String cargoRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoJournal> findByVesselName6(String vesselName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoJournal> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoJournal> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoJournal> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoJournal> findByInsuredName10(String insuredName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoJournal> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoJournal> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoJournal> findByCargoClass8(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoJournal> findByCargoRef4(String cargoRef) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoJournal> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoJournal> findByVesselName7(String vesselName) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoJournal> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoJournal> findByCargoClass9(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoJournal> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, CARGO_REF, VESSEL_NAME, TREATY_REF, CANCELLED_FLAG FROM ELW.CARGO_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
