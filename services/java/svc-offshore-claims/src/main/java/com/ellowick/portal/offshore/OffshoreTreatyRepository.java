/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreTreatyRepository - generated from the policy administration domain model; maintained by hand since 1997-07-14.
 */
package com.ellowick.portal.offshore;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads offshore treaty after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2025-10-16
 */
@Repository
public class OffshoreTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreTreaty> MAPPER = (rs, row) -> {
        OffshoreTreaty entity = new OffshoreTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public OffshoreTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreTreaty> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<OffshoreTreaty> findByCountryCode(String countryCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreTreaty> findByCreatedBy(String createdBy) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreTreaty> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTreaty> findByQuantity(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByQuantity2(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByPerilCode(String perilCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreTreaty> findByCreatedBy2(String createdBy) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreTreaty> findByPerilCode2(String perilCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreTreaty> findByTreatyRef(String treatyRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreTreaty> findByCreatedBy3(String createdBy) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreTreaty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreTreaty> findByQuantity3(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByQuantity4(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreTreaty> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreTreaty> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreTreaty> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreTreaty> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreTreaty> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreTreaty> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTreaty> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTreaty> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreTreaty> findByCountryCode2(String countryCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreTreaty> findByCountryCode3(String countryCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreTreaty> findByCreatedBy4(String createdBy) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreTreaty> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreTreaty> findByPerilCode3(String perilCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreTreaty> findByQuantity5(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByQuantity6(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByCountryCode4(String countryCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreTreaty> findByPerilCode4(String perilCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreTreaty> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreTreaty> findByCreatedBy5(String createdBy) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreTreaty> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTreaty> findByQuantity7(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByCreatedBy6(String createdBy) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreTreaty> findByQuantity8(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByQuantity9(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreTreaty> findByCreatedBy7(String createdBy) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreTreaty> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreTreaty> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTreaty> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreTreaty> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTreaty> findByOffshoreRef7(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTreaty> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreTreaty> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreTreaty> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<OffshoreTreaty> findByOffshoreRef8(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTreaty> findByCreatedBy8(String createdBy) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreTreaty> findByQuantity10(int quantity) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreTreaty> findByTreatyNo3(String treatyNo) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<OffshoreTreaty> findByTreatyNo4(String treatyNo) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<OffshoreTreaty> findByPerilCode5(String perilCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreTreaty> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreTreaty> findByTreatyNo5(String treatyNo) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<OffshoreTreaty> findByCountryCode5(String countryCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreTreaty> findByCountryCode6(String countryCode) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreTreaty> findByTreatyNo6(String treatyNo) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<OffshoreTreaty> findByTreatyNo7(String treatyNo) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<OffshoreTreaty> findByOffshoreRef9(String offshoreRef) {
        String sql = "SELECT TREATY_NO, OFFSHORE_REF, CREATED_TS, PERIL_CODE, TREATY_REF FROM ELW.OFFSHORE_TREATY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

}
