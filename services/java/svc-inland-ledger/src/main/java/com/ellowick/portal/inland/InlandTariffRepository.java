/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandTariffRepository - generated from the policy administration domain model; maintained by hand since 2000-05-05.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses inland tariff when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2003-10-25
 */
@Repository
public class InlandTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandTariff> MAPPER = (rs, row) -> {
        InlandTariff entity = new InlandTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public InlandTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandTariff> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandTariff> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandTariff> findByContactEmail(String contactEmail) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandTariff> findByPriority(int priority) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandTariff> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandTariff> findByInsuredName(String insuredName) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandTariff> findByInsuredName2(String insuredName) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandTariff> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandTariff> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandTariff> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandTariff> findByContactEmail2(String contactEmail) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandTariff> findByInsuredName3(String insuredName) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandTariff> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandTariff> findByInsuredName4(String insuredName) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandTariff> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandTariff> findByTreatyRef(String treatyRef) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandTariff> findByPriority2(int priority) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandTariff> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, INLAND_REF, TREATY_REF, PORT_OF_LOADING, EFFECTIVE_DATE FROM ELW.INLAND_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
