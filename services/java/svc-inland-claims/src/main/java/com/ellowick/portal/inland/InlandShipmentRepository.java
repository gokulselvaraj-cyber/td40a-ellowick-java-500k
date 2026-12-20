/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandShipmentRepository - generated from the policy administration domain model; maintained by hand since 2022-08-03.
 */
package com.ellowick.portal.inland;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates inland shipment when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2018-10-08
 */
@Repository
public class InlandShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandShipment> MAPPER = (rs, row) -> {
        InlandShipment entity = new InlandShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public InlandShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandShipment> findByCargoClass(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandShipment> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandShipment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandShipment> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandShipment> findByCountryCode(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandShipment> findByPriority(int priority) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandShipment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandShipment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandShipment> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandShipment> findByPriority2(int priority) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandShipment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandShipment> findByQuantity(int quantity) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandShipment> findByPriority3(int priority) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandShipment> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandShipment> findByCountryCode2(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandShipment> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandShipment> findByQuantity2(int quantity) {
        String sql = "SELECT SHIPMENT_NO, INLAND_REF, LIEN_FLAG, PRIORITY, BROKER_REF FROM ELW.INLAND_SHIPMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
