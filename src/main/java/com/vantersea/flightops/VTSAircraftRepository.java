package com.vantersea.flightops;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for Aircraft with the SQL it would run against vts_aircraft. */
public final class VTSAircraftRepository {
    static final String INSERT_AIRCRAFT = "INSERT INTO vts_aircraft (id, status, tail_number, max_takeoff_kg, seat_count) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, tail_number, max_takeoff_kg, seat_count FROM vts_aircraft WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_aircraft WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_aircraft SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_aircraft WHERE id = ?";

    private final Map<String, VTSAircraft> rows = new LinkedHashMap<>();
    private final VTSFlightopsAudit audit;

    public VTSAircraftRepository(VTSFlightopsAudit audit) {
        this.audit = audit;
    }

    public void save(VTSAircraft rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:aircraft");
    }

    public VTSAircraft find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSAircraft> findByTailNumber(String value) { return rows.values().stream().filter(r -> r.tailNumber().equals(value)).toList(); }

    public List<VTSAircraft> findByMaxTakeoffKgAtLeast(long min) { return rows.values().stream().filter(r -> r.maxTakeoffKg() >= min).toList(); }

    public List<VTSAircraft> findBySeatCountAtLeast(long min) { return rows.values().stream().filter(r -> r.seatCount() >= min).toList(); }

    public int size() { return rows.size(); }
}
