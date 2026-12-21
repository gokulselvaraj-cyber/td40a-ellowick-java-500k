package com.vantersea.controlcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoFlightPlan with the SQL it would run against vts_cargo_flight_plan. */
public final class VTSCargoFlightPlanRepository {
    static final String INSERT_CARGO_FLIGHT_PLAN = "INSERT INTO vts_cargo_flight_plan (id, status, route_code, trip_fuel_kg, alternates) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, route_code, trip_fuel_kg, alternates FROM vts_cargo_flight_plan WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_flight_plan WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_flight_plan SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_flight_plan WHERE id = ?";

    private final Map<String, VTSCargoFlightPlan> rows = new LinkedHashMap<>();
    private final VTSControlcargoAudit audit;

    public VTSCargoFlightPlanRepository(VTSControlcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoFlightPlan rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoflightplan");
    }

    public VTSCargoFlightPlan find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoFlightPlan> findByRouteCode(String value) { return rows.values().stream().filter(r -> r.routeCode().equals(value)).toList(); }

    public List<VTSCargoFlightPlan> findByTripFuelKgAtLeast(long min) { return rows.values().stream().filter(r -> r.tripFuelKg() >= min).toList(); }

    public List<VTSCargoFlightPlan> findByAlternatesAtLeast(long min) { return rows.values().stream().filter(r -> r.alternates() >= min).toList(); }

    public int size() { return rows.size(); }
}
