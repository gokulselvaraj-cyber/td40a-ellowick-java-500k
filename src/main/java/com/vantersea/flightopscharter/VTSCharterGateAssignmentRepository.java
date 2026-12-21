package com.vantersea.flightopscharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterGateAssignment with the SQL it would run against vts_charter_gate_assignment. */
public final class VTSCharterGateAssignmentRepository {
    static final String INSERT_CHARTER_GATE_ASSIGNMENT = "INSERT INTO vts_charter_gate_assignment (id, status, buffer_min, gate_code) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, buffer_min, gate_code FROM vts_charter_gate_assignment WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_gate_assignment WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_gate_assignment SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_gate_assignment WHERE id = ?";

    private final Map<String, VTSCharterGateAssignment> rows = new LinkedHashMap<>();
    private final VTSFlightopscharterAudit audit;

    public VTSCharterGateAssignmentRepository(VTSFlightopscharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterGateAssignment rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartergateassignment");
    }

    public VTSCharterGateAssignment find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterGateAssignment> findByBufferMinAtLeast(long min) { return rows.values().stream().filter(r -> r.bufferMin() >= min).toList(); }

    public List<VTSCharterGateAssignment> findByGateCode(String value) { return rows.values().stream().filter(r -> r.gateCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
