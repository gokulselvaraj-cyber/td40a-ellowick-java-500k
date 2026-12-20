/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetRouteRepository - generated from the policy administration domain model; maintained by hand since 2008-11-14.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves fleet route so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1995-09-15
 */
@Repository
public class FleetRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetRoute> MAPPER = (rs, row) -> {
        FleetRoute entity = new FleetRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public FleetRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetRoute> findByFleetRef(String fleetRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRoute> findByQuantity(int quantity) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRoute> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetRoute> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetRoute> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRoute> findByContactEmail(String contactEmail) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetRoute> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRoute> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetRoute> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRoute> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetRoute> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetRoute> findByRouteNo(String routeNo) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<FleetRoute> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRoute> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetRoute> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetRoute> findByFleetRef2(String fleetRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRoute> findByContactEmail3(String contactEmail) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetRoute> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetRoute> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRoute> findByRouteNo2(String routeNo) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<FleetRoute> findByContactEmail4(String contactEmail) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetRoute> findByFleetRef3(String fleetRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRoute> findByFleetRef4(String fleetRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRoute> findByQuantity2(int quantity) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRoute> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetRoute> findByRouteNo3(String routeNo) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<FleetRoute> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRoute> findByRouteNo4(String routeNo) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<FleetRoute> findByFleetRef5(String fleetRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRoute> findByFleetRef6(String fleetRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRoute> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetRoute> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetRoute> findByQuantity3(int quantity) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRoute> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetRoute> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetRoute> findByContactEmail5(String contactEmail) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetRoute> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRoute> findByContactEmail6(String contactEmail) {
        String sql = "SELECT ROUTE_NO, FLEET_REF, QUANTITY, TREATY_REF, BROKER_REF FROM ELW.FLEET_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
