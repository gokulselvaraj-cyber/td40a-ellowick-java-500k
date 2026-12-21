package com.vantersea.controlcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterFlightPlan with the SQL it would run against vts_charter_flight_plan. */
public final class VTSCharterFlightPlanRepository {
    static final String INSERT_CHARTER_FLIGHT_PLAN = "INSERT INTO vts_charter_flight_plan (id, status, alternates, trip_fuel_kg, route_code) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, alternates, trip_fuel_kg, route_code FROM vts_charter_flight_plan WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_flight_plan WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_flight_plan SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_flight_plan WHERE id = ?";

    private final Map<String, VTSCharterFlightPlan> rows = new LinkedHashMap<>();
    private final VTSControlcharterAudit audit;

    public VTSCharterFlightPlanRepository(VTSControlcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterFlightPlan rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterflightplan");
    }

    public VTSCharterFlightPlan find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterFlightPlan> findByAlternatesAtLeast(long min) { return rows.values().stream().filter(r -> r.alternates() >= min).toList(); }

    public List<VTSCharterFlightPlan> findByTripFuelKgAtLeast(long min) { return rows.values().stream().filter(r -> r.tripFuelKg() >= min).toList(); }

    public List<VTSCharterFlightPlan> findByRouteCode(String value) { return rows.values().stream().filter(r -> r.routeCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
