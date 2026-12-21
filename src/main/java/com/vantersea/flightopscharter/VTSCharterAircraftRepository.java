package com.vantersea.flightopscharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterAircraft with the SQL it would run against vts_charter_aircraft. */
public final class VTSCharterAircraftRepository {
    static final String INSERT_CHARTER_AIRCRAFT = "INSERT INTO vts_charter_aircraft (id, status, seat_count, tail_number, max_takeoff_kg) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, seat_count, tail_number, max_takeoff_kg FROM vts_charter_aircraft WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_aircraft WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_aircraft SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_aircraft WHERE id = ?";

    private final Map<String, VTSCharterAircraft> rows = new LinkedHashMap<>();
    private final VTSFlightopscharterAudit audit;

    public VTSCharterAircraftRepository(VTSFlightopscharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterAircraft rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charteraircraft");
    }

    public VTSCharterAircraft find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterAircraft> findBySeatCountAtLeast(long min) { return rows.values().stream().filter(r -> r.seatCount() >= min).toList(); }

    public List<VTSCharterAircraft> findByTailNumber(String value) { return rows.values().stream().filter(r -> r.tailNumber().equals(value)).toList(); }

    public List<VTSCharterAircraft> findByMaxTakeoffKgAtLeast(long min) { return rows.values().stream().filter(r -> r.maxTakeoffKg() >= min).toList(); }

    public int size() { return rows.size(); }
}
