/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityReferralRepository - generated from the policy administration domain model; maintained by hand since 1999-02-02.
 */
package com.ellowick.portal.liability;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses liability referral when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2008-08-02
 */
@Repository
public class LiabilityReferralRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityReferral> MAPPER = (rs, row) -> {
        LiabilityReferral entity = new LiabilityReferral();
        entity.setReferralNo(rs.getString("REFERRAL_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public LiabilityReferralRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityReferral> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityReferral> findByPerilCode(String perilCode) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReferral> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReferral> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityReferral> findByQuantity(int quantity) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityReferral> findByReferralNo(String referralNo) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<LiabilityReferral> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityReferral> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityReferral> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReferral> findByReferralNo2(String referralNo) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<LiabilityReferral> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityReferral> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReferral> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityReferral> findByPerilCode2(String perilCode) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReferral> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityReferral> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityReferral> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityReferral> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityReferral> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityReferral> findByQuantity2(int quantity) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityReferral> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityReferral> findByReferralNo3(String referralNo) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<LiabilityReferral> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityReferral> findByLineCount(int lineCount) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityReferral> findByPerilCode3(String perilCode) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReferral> findByReferralNo4(String referralNo) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<LiabilityReferral> findByLineCount2(int lineCount) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityReferral> findByTreatyRef(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityReferral> findByReferralNo5(String referralNo) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<LiabilityReferral> findByPerilCode4(String perilCode) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReferral> findByQuantity3(int quantity) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityReferral> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityReferral> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityReferral> findByQuantity4(int quantity) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityReferral> findByQuantity5(int quantity) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityReferral> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReferral> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityReferral> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityReferral> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityReferral> findByReferralNo6(String referralNo) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<LiabilityReferral> findByPerilCode5(String perilCode) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReferral> findByLineCount3(int lineCount) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityReferral> findByPerilCode6(String perilCode) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReferral> findByReferralNo7(String referralNo) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<LiabilityReferral> findByReferralNo8(String referralNo) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<LiabilityReferral> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReferral> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityReferral> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityReferral> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityReferral> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityReferral> findByPerilCode7(String perilCode) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReferral> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReferral> findByLiabilityRef7(String liabilityRef) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReferral> findByQuantity6(int quantity) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityReferral> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, LIABILITY_REF, PERIL_CODE, LIEN_FLAG, PORT_OF_DISCHARGE FROM ELW.LIABILITY_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

}
