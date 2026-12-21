package com.vantersea.flightops;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for GateAssignment with the SQL it would run against vts_gate_assignment. */
public final class VTSGateAssignmentRepository {
    static final String INSERT_GATE_ASSIGNMENT = "INSERT INTO vts_gate_assignment (id, status, gate_code, buffer_min, remote) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, gate_code, buffer_min, remote FROM vts_gate_assignment WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_gate_assignment WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_gate_assignment SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_gate_assignment WHERE id = ?";

    private final Map<String, VTSGateAssignment> rows = new LinkedHashMap<>();
    private final VTSFlightopsAudit audit;

    public VTSGateAssignmentRepository(VTSFlightopsAudit audit) {
        this.audit = audit;
    }

    public void save(VTSGateAssignment rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:gateassignment");
    }

    public VTSGateAssignment find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSGateAssignment> findByGateCode(String value) { return rows.values().stream().filter(r -> r.gateCode().equals(value)).toList(); }

    public List<VTSGateAssignment> findByBufferMinAtLeast(long min) { return rows.values().stream().filter(r -> r.bufferMin() >= min).toList(); }

    public List<VTSGateAssignment> findWithRemote() { return rows.values().stream().filter(r -> r.remote()).toList(); }

    public int size() { return rows.size(); }
}
