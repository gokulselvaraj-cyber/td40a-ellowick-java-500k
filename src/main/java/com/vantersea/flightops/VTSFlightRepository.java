package com.vantersea.flightops;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for Flight with the SQL it would run against vts_flight. */
public final class VTSFlightRepository {
    static final String INSERT_FLIGHT = "INSERT INTO vts_flight (id, status, flight_no, pax_count, planned_block_min, fare_class) VALUES (?, ?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, flight_no, pax_count, planned_block_min, fare_class FROM vts_flight WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_flight WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_flight SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_flight WHERE id = ?";

    private final Map<String, VTSFlight> rows = new LinkedHashMap<>();
    private final VTSFlightopsAudit audit;

    public VTSFlightRepository(VTSFlightopsAudit audit) {
        this.audit = audit;
    }

    public void save(VTSFlight rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:flight");
    }

    public VTSFlight find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSFlight> findByFlightNo(String value) { return rows.values().stream().filter(r -> r.flightNo().equals(value)).toList(); }

    public List<VTSFlight> findByPaxCountAtLeast(long min) { return rows.values().stream().filter(r -> r.paxCount() >= min).toList(); }

    public List<VTSFlight> findByPlannedBlockMinAtLeast(long min) { return rows.values().stream().filter(r -> r.plannedBlockMin() >= min).toList(); }

    public List<VTSFlight> findByFareClass(String value) { return rows.values().stream().filter(r -> r.fareClass().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
