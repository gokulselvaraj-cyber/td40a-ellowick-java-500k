/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineLimitRepository - generated from the policy administration domain model; maintained by hand since 2012-03-14.
 */
package com.ellowick.portal.marine;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates marine limit after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 1995-03-27
 */
@Repository
public class MarineLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineLimit> MAPPER = (rs, row) -> {
        MarineLimit entity = new MarineLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public MarineLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<MarineLimit> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineLimit> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineLimit> findByMarineRef(String marineRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineLimit> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineLimit> findByRemarks(String remarks) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineLimit> findByMarineRef2(String marineRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineLimit> findByRemarks2(String remarks) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineLimit> findByCountryCode(String countryCode) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineLimit> findByMarineRef3(String marineRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineLimit> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineLimit> findByInsuredName(String insuredName) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineLimit> findByVesselName(String vesselName) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineLimit> findByCountryCode2(String countryCode) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineLimit> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineLimit> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineLimit> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineLimit> findByMarineRef4(String marineRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineLimit> findByCountryCode3(String countryCode) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineLimit> findByTreatyRef(String treatyRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineLimit> findByCountryCode4(String countryCode) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineLimit> findByMarineRef5(String marineRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineLimit> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineLimit> findByRemarks3(String remarks) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineLimit> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineLimit> findByInsuredName2(String insuredName) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineLimit> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineLimit> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineLimit> findByInsuredName3(String insuredName) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineLimit> findByVesselName2(String vesselName) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineLimit> findByMarineRef6(String marineRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineLimit> findByRemarks4(String remarks) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineLimit> findByMarineRef7(String marineRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineLimit> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineLimit> findByLimitNo2(String limitNo) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<MarineLimit> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineLimit> findByCountryCode5(String countryCode) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineLimit> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineLimit> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineLimit> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineLimit> findByVesselName3(String vesselName) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineLimit> findByInsuredName4(String insuredName) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineLimit> findByVesselName4(String vesselName) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineLimit> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineLimit> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineLimit> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineLimit> findByRemarks5(String remarks) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineLimit> findByLimitNo3(String limitNo) {
        String sql = "SELECT LIMIT_NO, MARINE_REF, PORT_OF_LOADING, BROKER_REF, TREATY_REF FROM ELW.MARINE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

}
