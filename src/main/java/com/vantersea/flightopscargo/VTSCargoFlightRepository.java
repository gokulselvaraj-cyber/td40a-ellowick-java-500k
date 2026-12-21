package com.vantersea.flightopscargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoFlight with the SQL it would run against vts_cargo_flight. */
public final class VTSCargoFlightRepository {
    static final String INSERT_CARGO_FLIGHT = "INSERT INTO vts_cargo_flight (id, status, flight_no, planned_block_min, fare_class, pax_count) VALUES (?, ?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, flight_no, planned_block_min, fare_class, pax_count FROM vts_cargo_flight WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_flight WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_flight SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_flight WHERE id = ?";

    private final Map<String, VTSCargoFlight> rows = new LinkedHashMap<>();
    private final VTSFlightopscargoAudit audit;

    public VTSCargoFlightRepository(VTSFlightopscargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoFlight rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoflight");
    }

    public VTSCargoFlight find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoFlight> findByFlightNo(String value) { return rows.values().stream().filter(r -> r.flightNo().equals(value)).toList(); }

    public List<VTSCargoFlight> findByPlannedBlockMinAtLeast(long min) { return rows.values().stream().filter(r -> r.plannedBlockMin() >= min).toList(); }

    public List<VTSCargoFlight> findByFareClass(String value) { return rows.values().stream().filter(r -> r.fareClass().equals(value)).toList(); }

    public List<VTSCargoFlight> findByPaxCountAtLeast(long min) { return rows.values().stream().filter(r -> r.paxCount() >= min).toList(); }

    public int size() { return rows.size(); }
}
