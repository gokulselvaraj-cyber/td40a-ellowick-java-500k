/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityDocumentRepository - generated from the policy administration domain model; maintained by hand since 2002-10-02.
 */
package com.ellowick.claims.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags liability document when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1999-01-07
 */
@Repository
public class LiabilityDocumentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityDocument> MAPPER = (rs, row) -> {
        LiabilityDocument entity = new LiabilityDocument();
        entity.setDocumentNo(rs.getString("DOCUMENT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public LiabilityDocumentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityDocument> findByContactEmail(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityDocument> findByCountryCode(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityDocument> findByCountryCode2(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityDocument> findByDocumentNo(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<LiabilityDocument> findByContactEmail2(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityDocument> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityDocument> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityDocument> findByTreatyRef(String treatyRef) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityDocument> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityDocument> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDocument> findByContactEmail3(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityDocument> findByRemarks(String remarks) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityDocument> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDocument> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityDocument> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityDocument> findByDocumentNo2(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<LiabilityDocument> findByRemarks2(String remarks) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityDocument> findByRemarks3(String remarks) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityDocument> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDocument> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityDocument> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityDocument> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityDocument> findByContactEmail4(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityDocument> findByCountryCode3(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityDocument> findByContactEmail5(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityDocument> findByRemarks4(String remarks) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityDocument> findByDocumentNo3(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<LiabilityDocument> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDocument> findByDocumentNo4(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<LiabilityDocument> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityDocument> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityDocument> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT DOCUMENT_NO, LIABILITY_REF, RESERVE_AMOUNT, PORT_OF_LOADING, TREATY_REF FROM ELW.LIABILITY_DOCUMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
