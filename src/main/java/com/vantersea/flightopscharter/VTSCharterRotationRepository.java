package com.vantersea.flightopscharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterRotation with the SQL it would run against vts_charter_rotation. */
public final class VTSCharterRotationRepository {
    static final String INSERT_CHARTER_ROTATION = "INSERT INTO vts_charter_rotation (id, status, tail_swap_allowed, leg_count, rotation_id) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, tail_swap_allowed, leg_count, rotation_id FROM vts_charter_rotation WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_rotation WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_rotation SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_rotation WHERE id = ?";

    private final Map<String, VTSCharterRotation> rows = new LinkedHashMap<>();
    private final VTSFlightopscharterAudit audit;

    public VTSCharterRotationRepository(VTSFlightopscharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterRotation rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterrotation");
    }

    public VTSCharterRotation find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterRotation> findWithTailSwapAllowed() { return rows.values().stream().filter(r -> r.tailSwapAllowed()).toList(); }

    public List<VTSCharterRotation> findByLegCountAtLeast(long min) { return rows.values().stream().filter(r -> r.legCount() >= min).toList(); }

    public List<VTSCharterRotation> findByRotationId(String value) { return rows.values().stream().filter(r -> r.rotationId().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
