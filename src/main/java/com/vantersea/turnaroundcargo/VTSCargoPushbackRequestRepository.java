package com.vantersea.turnaroundcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoPushbackRequest with the SQL it would run against vts_cargo_pushback_request. */
public final class VTSCargoPushbackRequestRepository {
    static final String INSERT_CARGO_PUSHBACK_REQUEST = "INSERT INTO vts_cargo_pushback_request (id, status, towbar_free, heading_deg) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, towbar_free, heading_deg FROM vts_cargo_pushback_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_pushback_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_pushback_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_pushback_request WHERE id = ?";

    private final Map<String, VTSCargoPushbackRequest> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcargoAudit audit;

    public VTSCargoPushbackRequestRepository(VTSTurnaroundcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoPushbackRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargopushbackrequest");
    }

    public VTSCargoPushbackRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoPushbackRequest> findWithTowbarFree() { return rows.values().stream().filter(r -> r.towbarFree()).toList(); }

    public List<VTSCargoPushbackRequest> findByHeadingDegAtLeast(long min) { return rows.values().stream().filter(r -> r.headingDeg() >= min).toList(); }

    public int size() { return rows.size(); }
}
