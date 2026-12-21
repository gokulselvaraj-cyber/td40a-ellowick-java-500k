package com.vantersea.flightopscharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterFlight with the SQL it would run against vts_charter_flight. */
public final class VTSCharterFlightRepository {
    static final String INSERT_CHARTER_FLIGHT = "INSERT INTO vts_charter_flight (id, status, planned_block_min, fare_class, pax_count, flight_no) VALUES (?, ?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, planned_block_min, fare_class, pax_count, flight_no FROM vts_charter_flight WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_flight WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_flight SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_flight WHERE id = ?";

    private final Map<String, VTSCharterFlight> rows = new LinkedHashMap<>();
    private final VTSFlightopscharterAudit audit;

    public VTSCharterFlightRepository(VTSFlightopscharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterFlight rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterflight");
    }

    public VTSCharterFlight find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterFlight> findByPlannedBlockMinAtLeast(long min) { return rows.values().stream().filter(r -> r.plannedBlockMin() >= min).toList(); }

    public List<VTSCharterFlight> findByFareClass(String value) { return rows.values().stream().filter(r -> r.fareClass().equals(value)).toList(); }

    public List<VTSCharterFlight> findByPaxCountAtLeast(long min) { return rows.values().stream().filter(r -> r.paxCount() >= min).toList(); }

    public List<VTSCharterFlight> findByFlightNo(String value) { return rows.values().stream().filter(r -> r.flightNo().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
