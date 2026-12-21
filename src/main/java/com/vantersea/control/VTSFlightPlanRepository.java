package com.vantersea.control;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for FlightPlan with the SQL it would run against vts_flight_plan. */
public final class VTSFlightPlanRepository {
    static final String INSERT_FLIGHT_PLAN = "INSERT INTO vts_flight_plan (id, status, route_code, alternates, trip_fuel_kg) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, route_code, alternates, trip_fuel_kg FROM vts_flight_plan WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_flight_plan WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_flight_plan SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_flight_plan WHERE id = ?";

    private final Map<String, VTSFlightPlan> rows = new LinkedHashMap<>();
    private final VTSControlAudit audit;

    public VTSFlightPlanRepository(VTSControlAudit audit) {
        this.audit = audit;
    }

    public void save(VTSFlightPlan rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:flightplan");
    }

    public VTSFlightPlan find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSFlightPlan> findByRouteCode(String value) { return rows.values().stream().filter(r -> r.routeCode().equals(value)).toList(); }

    public List<VTSFlightPlan> findByAlternatesAtLeast(long min) { return rows.values().stream().filter(r -> r.alternates() >= min).toList(); }

    public List<VTSFlightPlan> findByTripFuelKgAtLeast(long min) { return rows.values().stream().filter(r -> r.tripFuelKg() >= min).toList(); }

    public int size() { return rows.size(); }
}
