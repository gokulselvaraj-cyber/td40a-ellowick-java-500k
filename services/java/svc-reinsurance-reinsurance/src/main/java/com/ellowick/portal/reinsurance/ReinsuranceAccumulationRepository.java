/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceAccumulationRepository - generated from the policy administration domain model; maintained by hand since 2025-02-07.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on reinsurance accumulation when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2015-07-13
 */
@Repository
public class ReinsuranceAccumulationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceAccumulation> MAPPER = (rs, row) -> {
        ReinsuranceAccumulation entity = new ReinsuranceAccumulation();
        entity.setAccumulationNo(rs.getString("ACCUMULATION_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public ReinsuranceAccumulationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByAccumulationNo(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ReinsuranceAccumulation> findByContainerCount(int containerCount) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceAccumulation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByCountryCode(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceAccumulation> findByContainerCount2(int containerCount) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceAccumulation> findByRemarks(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceAccumulation> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceAccumulation> findByCountryCode2(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceAccumulation> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByAccumulationNo2(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ReinsuranceAccumulation> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceAccumulation> findByAccumulationNo3(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ReinsuranceAccumulation> findByAccumulationNo4(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ReinsuranceAccumulation> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceAccumulation> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByAccumulationNo5(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ReinsuranceAccumulation> findByRemarks2(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceAccumulation> findByRemarks3(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceAccumulation> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByAccumulationNo6(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ReinsuranceAccumulation> findByRemarks4(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceAccumulation> findByStatusCode(String statusCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceAccumulation> findByStatusCode2(String statusCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceAccumulation> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceAccumulation> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceAccumulation> findByContainerCount3(int containerCount) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceAccumulation> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceAccumulation> findByContainerCount4(int containerCount) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByRemarks5(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceAccumulation> findByContainerCount5(int containerCount) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByStatusCode3(String statusCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceAccumulation> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByRemarks6(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceAccumulation> findByRemarks7(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceAccumulation> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceAccumulation> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceAccumulation> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef6(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByStatusCode4(String statusCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceAccumulation> findByContainerCount6(int containerCount) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceAccumulation> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceAccumulation> findByAccumulationNo7(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef7(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByAccumulationNo8(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ReinsuranceAccumulation> findByCountryCode3(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceAccumulation> findByStatusCode5(String statusCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceAccumulation> findByCountryCode4(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef8(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByRatePct9(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceAccumulation> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceAccumulation> findByReinsuranceRef9(String reinsuranceRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAccumulation> findByCountryCode5(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceAccumulation> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceAccumulation> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceAccumulation> findByContainerCount7(int containerCount) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceAccumulation> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, REINSURANCE_REF, COUNTRY_CODE, TREATY_REF, RATE_PCT FROM ELW.REINSURANCE_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
