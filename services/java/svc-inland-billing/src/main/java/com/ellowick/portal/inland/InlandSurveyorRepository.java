/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandSurveyorRepository - generated from the policy administration domain model; maintained by hand since 2002-08-17.
 */
package com.ellowick.portal.inland;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles inland surveyor when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 1995-06-03
 */
@Repository
public class InlandSurveyorRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandSurveyor> MAPPER = (rs, row) -> {
        InlandSurveyor entity = new InlandSurveyor();
        entity.setSurveyorNo(rs.getString("SURVEYOR_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public InlandSurveyorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandSurveyor> findByQuantity(int quantity) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandSurveyor> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandSurveyor> findByInlandRef(String inlandRef) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSurveyor> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSurveyor> findByInsuredName(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandSurveyor> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSurveyor> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSurveyor> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSurveyor> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandSurveyor> findByQuantity2(int quantity) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandSurveyor> findByInlandRef2(String inlandRef) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSurveyor> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSurveyor> findByQuantity3(int quantity) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandSurveyor> findBySurveyorNo(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<InlandSurveyor> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandSurveyor> findByInsuredName2(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandSurveyor> findByInsuredName3(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, INLAND_REF, LIEN_FLAG, QUANTITY, INSURED_NAME FROM ELW.INLAND_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
