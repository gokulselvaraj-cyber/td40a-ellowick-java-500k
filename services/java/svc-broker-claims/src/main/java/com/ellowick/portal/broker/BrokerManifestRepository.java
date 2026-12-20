/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerManifestRepository - generated from the policy administration domain model; maintained by hand since 2016-06-19.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates broker manifest for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2010-11-20
 */
@Repository
public class BrokerManifestRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerManifest> MAPPER = (rs, row) -> {
        BrokerManifest entity = new BrokerManifest();
        entity.setManifestNo(rs.getString("MANIFEST_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public BrokerManifestRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerManifest> findByPerilCode(String perilCode) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerManifest> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerManifest> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerManifest> findByContainerCount(int containerCount) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerManifest> findByPerilCode2(String perilCode) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerManifest> findByManifestNo(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<BrokerManifest> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerManifest> findByManifestNo2(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<BrokerManifest> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerManifest> findByManifestNo3(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<BrokerManifest> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerManifest> findByContainerCount2(int containerCount) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerManifest> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerManifest> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerManifest> findByBrokerRef(String brokerRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerManifest> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerManifest> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerManifest> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerManifest> findByVoyageRef(String voyageRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerManifest> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerManifest> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerManifest> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerManifest> findByPerilCode3(String perilCode) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerManifest> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerManifest> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerManifest> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerManifest> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerManifest> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerManifest> findByManifestNo4(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<BrokerManifest> findByContactEmail(String contactEmail) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerManifest> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerManifest> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerManifest> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerManifest> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerManifest> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerManifest> findByContactEmail2(String contactEmail) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerManifest> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerManifest> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT MANIFEST_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, CANCELLED_FLAG FROM ELW.BROKER_MANIFEST WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
