/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityPremiumRepository - generated from the policy administration domain model; maintained by hand since 2009-01-21.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles liability premium when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2018-10-11
 */
@Repository
public class LiabilityPremiumRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityPremium> MAPPER = (rs, row) -> {
        LiabilityPremium entity = new LiabilityPremium();
        entity.setPremiumNo(rs.getString("PREMIUM_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public LiabilityPremiumRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityPremium> findByLineCount(int lineCount) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPremium> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityPremium> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPremium> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityPremium> findByPremiumNo(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<LiabilityPremium> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPremium> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityPremium> findByLineCount2(int lineCount) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPremium> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityPremium> findByPremiumNo2(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<LiabilityPremium> findByCreatedBy(String createdBy) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityPremium> findByContactEmail(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityPremium> findByCreatedBy2(String createdBy) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityPremium> findByCreatedBy3(String createdBy) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityPremium> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPremium> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPremium> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPremium> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityPremium> findByBrokerRef(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityPremium> findByPriority(int priority) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityPremium> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityPremium> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPremium> findByCreatedBy4(String createdBy) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityPremium> findByContactEmail2(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityPremium> findByPriority2(int priority) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityPremium> findByCreatedBy5(String createdBy) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityPremium> findByContactEmail3(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityPremium> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityPremium> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityPremium> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityPremium> findByCreatedBy6(String createdBy) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityPremium> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityPremium> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityPremium> findByContactEmail4(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, LIABILITY_REF, TREATY_REF, PRIORITY, PORT_OF_LOADING FROM ELW.LIABILITY_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
