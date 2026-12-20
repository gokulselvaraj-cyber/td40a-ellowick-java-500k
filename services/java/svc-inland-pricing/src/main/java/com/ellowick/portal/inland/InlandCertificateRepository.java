/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandCertificateRepository - generated from the policy administration domain model; maintained by hand since 2021-04-09.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on inland certificate when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2022-09-07
 */
@Repository
public class InlandCertificateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandCertificate> MAPPER = (rs, row) -> {
        InlandCertificate entity = new InlandCertificate();
        entity.setCertificateNo(rs.getString("CERTIFICATE_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public InlandCertificateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandCertificate> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandCertificate> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCertificate> findByContactEmail(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCertificate> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCertificate> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCertificate> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCertificate> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCertificate> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCertificate> findByStatusCode(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCertificate> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandCertificate> findByRemarks(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandCertificate> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandCertificate> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCertificate> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCertificate> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandCertificate> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCertificate> findByCertificateNo(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<InlandCertificate> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCertificate> findByRemarks2(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandCertificate> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCertificate> findByStatusCode2(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCertificate> findByRemarks3(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandCertificate> findByStatusCode3(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCertificate> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandCertificate> findByRemarks4(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandCertificate> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCertificate> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCertificate> findByCertificateNo2(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<InlandCertificate> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCertificate> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandCertificate> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandCertificate> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCertificate> findByRemarks5(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandCertificate> findByRemarks6(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandCertificate> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCertificate> findByInlandRef(String inlandRef) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCertificate> findByStatusCode4(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCertificate> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCertificate> findByStatusCode5(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCertificate> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCertificate> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCertificate> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCertificate> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCertificate> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCertificate> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCertificate> findByInlandRef2(String inlandRef) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCertificate> findByInlandRef3(String inlandRef) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCertificate> findByStatusCode6(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, INLAND_REF, STATUS_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.INLAND_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

}
