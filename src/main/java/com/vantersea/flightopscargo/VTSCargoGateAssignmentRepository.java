package com.vantersea.flightopscargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoGateAssignment with the SQL it would run against vts_cargo_gate_assignment. */
public final class VTSCargoGateAssignmentRepository {
    static final String INSERT_CARGO_GATE_ASSIGNMENT = "INSERT INTO vts_cargo_gate_assignment (id, status, gate_code, buffer_min) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, gate_code, buffer_min FROM vts_cargo_gate_assignment WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_gate_assignment WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_gate_assignment SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_gate_assignment WHERE id = ?";

    private final Map<String, VTSCargoGateAssignment> rows = new LinkedHashMap<>();
    private final VTSFlightopscargoAudit audit;

    public VTSCargoGateAssignmentRepository(VTSFlightopscargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoGateAssignment rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargogateassignment");
    }

    public VTSCargoGateAssignment find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoGateAssignment> findByGateCode(String value) { return rows.values().stream().filter(r -> r.gateCode().equals(value)).toList(); }

    public List<VTSCargoGateAssignment> findByBufferMinAtLeast(long min) { return rows.values().stream().filter(r -> r.bufferMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
