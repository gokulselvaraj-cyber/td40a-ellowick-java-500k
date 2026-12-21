package com.vantersea.flightopscargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoAircraft with the SQL it would run against vts_cargo_aircraft. */
public final class VTSCargoAircraftRepository {
    static final String INSERT_CARGO_AIRCRAFT = "INSERT INTO vts_cargo_aircraft (id, status, max_takeoff_kg, tail_number, seat_count) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, max_takeoff_kg, tail_number, seat_count FROM vts_cargo_aircraft WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_aircraft WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_aircraft SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_aircraft WHERE id = ?";

    private final Map<String, VTSCargoAircraft> rows = new LinkedHashMap<>();
    private final VTSFlightopscargoAudit audit;

    public VTSCargoAircraftRepository(VTSFlightopscargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoAircraft rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoaircraft");
    }

    public VTSCargoAircraft find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoAircraft> findByMaxTakeoffKgAtLeast(long min) { return rows.values().stream().filter(r -> r.maxTakeoffKg() >= min).toList(); }

    public List<VTSCargoAircraft> findByTailNumber(String value) { return rows.values().stream().filter(r -> r.tailNumber().equals(value)).toList(); }

    public List<VTSCargoAircraft> findBySeatCountAtLeast(long min) { return rows.values().stream().filter(r -> r.seatCount() >= min).toList(); }

    public int size() { return rows.size(); }
}
