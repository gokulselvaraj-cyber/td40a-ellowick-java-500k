/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreLineslipRepository - generated from the policy administration domain model; maintained by hand since 1994-07-06.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags offshore lineslip for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2021-08-12
 */
@Repository
public class OffshoreLineslipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreLineslip> MAPPER = (rs, row) -> {
        OffshoreLineslip entity = new OffshoreLineslip();
        entity.setLineslipNo(rs.getString("LINESLIP_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public OffshoreLineslipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreLineslip> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLineslip> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLineslip> findByPerilCode(String perilCode) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreLineslip> findByTreatyRef(String treatyRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreLineslip> findByPerilCode2(String perilCode) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreLineslip> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreLineslip> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreLineslip> findByLineslipNo(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<OffshoreLineslip> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLineslip> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreLineslip> findByLineslipNo2(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<OffshoreLineslip> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreLineslip> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreLineslip> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreLineslip> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLineslip> findByContainerCount(int containerCount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreLineslip> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreLineslip> findByPerilCode3(String perilCode) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreLineslip> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLineslip> findByRemarks(String remarks) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreLineslip> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLineslip> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreLineslip> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreLineslip> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLineslip> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreLineslip> findByLineCount(int lineCount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreLineslip> findByRemarks2(String remarks) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreLineslip> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreLineslip> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreLineslip> findByPerilCode4(String perilCode) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreLineslip> findByLineCount2(int lineCount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreLineslip> findByLineCount3(int lineCount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreLineslip> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreLineslip> findByRemarks3(String remarks) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreLineslip> findByLineslipNo3(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<OffshoreLineslip> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreLineslip> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreLineslip> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreLineslip> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreLineslip> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLineslip> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreLineslip> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreLineslip> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreLineslip> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreLineslip> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT LINESLIP_NO, OFFSHORE_REF, PERIL_CODE, TREATY_REF, BROKER_REF FROM ELW.OFFSHORE_LINESLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
