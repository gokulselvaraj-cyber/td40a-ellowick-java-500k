package com.vantersea.flightopscargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoRotation with the SQL it would run against vts_cargo_rotation. */
public final class VTSCargoRotationRepository {
    static final String INSERT_CARGO_ROTATION = "INSERT INTO vts_cargo_rotation (id, status, tail_swap_allowed, leg_count, rotation_id) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, tail_swap_allowed, leg_count, rotation_id FROM vts_cargo_rotation WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_rotation WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_rotation SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_rotation WHERE id = ?";

    private final Map<String, VTSCargoRotation> rows = new LinkedHashMap<>();
    private final VTSFlightopscargoAudit audit;

    public VTSCargoRotationRepository(VTSFlightopscargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoRotation rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargorotation");
    }

    public VTSCargoRotation find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoRotation> findWithTailSwapAllowed() { return rows.values().stream().filter(r -> r.tailSwapAllowed()).toList(); }

    public List<VTSCargoRotation> findByLegCountAtLeast(long min) { return rows.values().stream().filter(r -> r.legCount() >= min).toList(); }

    public List<VTSCargoRotation> findByRotationId(String value) { return rows.values().stream().filter(r -> r.rotationId().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
