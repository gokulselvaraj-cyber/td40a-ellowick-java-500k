/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2008-04-23.
 */
package com.ellowick.portal.offshore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens offshore warranty before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2020-01-04
 */
@Repository
public class OffshoreWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreWarranty> MAPPER = (rs, row) -> {
        OffshoreWarranty entity = new OffshoreWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public OffshoreWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreWarranty> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreWarranty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreWarranty> findByContainerCount(int containerCount) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreWarranty> findByContactEmail(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreWarranty> findByContactEmail2(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreWarranty> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<OffshoreWarranty> findByCountryCode(String countryCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreWarranty> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByRemarks(String remarks) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreWarranty> findByCountryCode2(String countryCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreWarranty> findByCountryCode3(String countryCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreWarranty> findByWarrantyNo2(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<OffshoreWarranty> findByContactEmail3(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreWarranty> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreWarranty> findByStatusCode(String statusCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreWarranty> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreWarranty> findByRemarks2(String remarks) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreWarranty> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreWarranty> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByWarrantyNo3(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<OffshoreWarranty> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreWarranty> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreWarranty> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreWarranty> findByCountryCode4(String countryCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreWarranty> findByContainerCount2(int containerCount) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreWarranty> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreWarranty> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreWarranty> findByWarrantyNo4(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<OffshoreWarranty> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreWarranty> findByContainerCount3(int containerCount) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreWarranty> findByCountryCode5(String countryCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreWarranty> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreWarranty> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreWarranty> findByCountryCode6(String countryCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreWarranty> findByWarrantyNo5(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<OffshoreWarranty> findByContactEmail4(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreWarranty> findByContainerCount4(int containerCount) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreWarranty> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByWarrantyNo6(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<OffshoreWarranty> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreWarranty> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreWarranty> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByWarrantyNo7(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<OffshoreWarranty> findByContainerCount5(int containerCount) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreWarranty> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreWarranty> findByPortOfLoading8(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreWarranty> findByPortOfLoading9(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreWarranty> findByStatusCode2(String statusCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreWarranty> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreWarranty> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreWarranty> findByRemarks3(String remarks) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreWarranty> findByStatusCode3(String statusCode) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreWarranty> findByContainerCount6(int containerCount) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreWarranty> findByContactEmail5(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreWarranty> findByContainerCount7(int containerCount) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreWarranty> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreWarranty> findByPortOfLoading10(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreWarranty> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, OFFSHORE_REF, PORT_OF_LOADING, LIEN_FLAG, REMARKS FROM ELW.OFFSHORE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
