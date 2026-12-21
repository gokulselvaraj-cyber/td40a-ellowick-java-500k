package com.vantersea.flightops;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for Rotation with the SQL it would run against vts_rotation. */
public final class VTSRotationRepository {
    static final String INSERT_ROTATION = "INSERT INTO vts_rotation (id, status, rotation_id, leg_count, tail_swap_allowed) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, rotation_id, leg_count, tail_swap_allowed FROM vts_rotation WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_rotation WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_rotation SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_rotation WHERE id = ?";

    private final Map<String, VTSRotation> rows = new LinkedHashMap<>();
    private final VTSFlightopsAudit audit;

    public VTSRotationRepository(VTSFlightopsAudit audit) {
        this.audit = audit;
    }

    public void save(VTSRotation rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:rotation");
    }

    public VTSRotation find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSRotation> findByRotationId(String value) { return rows.values().stream().filter(r -> r.rotationId().equals(value)).toList(); }

    public List<VTSRotation> findByLegCountAtLeast(long min) { return rows.values().stream().filter(r -> r.legCount() >= min).toList(); }

    public List<VTSRotation> findWithTailSwapAllowed() { return rows.values().stream().filter(r -> r.tailSwapAllowed()).toList(); }

    public int size() { return rows.size(); }
}
