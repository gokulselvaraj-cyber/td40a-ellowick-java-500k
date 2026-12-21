package com.vantersea.turnaround;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for PushbackRequest with the SQL it would run against vts_pushback_request. */
public final class VTSPushbackRequestRepository {
    static final String INSERT_PUSHBACK_REQUEST = "INSERT INTO vts_pushback_request (id, status, push_delay_sec, towbar_free, heading_deg) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, push_delay_sec, towbar_free, heading_deg FROM vts_pushback_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_pushback_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_pushback_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_pushback_request WHERE id = ?";

    private final Map<String, VTSPushbackRequest> rows = new LinkedHashMap<>();
    private final VTSTurnaroundAudit audit;

    public VTSPushbackRequestRepository(VTSTurnaroundAudit audit) {
        this.audit = audit;
    }

    public void save(VTSPushbackRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:pushbackrequest");
    }

    public VTSPushbackRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSPushbackRequest> findByPushDelaySecAtLeast(long min) { return rows.values().stream().filter(r -> r.pushDelaySec() >= min).toList(); }

    public List<VTSPushbackRequest> findWithTowbarFree() { return rows.values().stream().filter(r -> r.towbarFree()).toList(); }

    public List<VTSPushbackRequest> findByHeadingDegAtLeast(long min) { return rows.values().stream().filter(r -> r.headingDeg() >= min).toList(); }

    public int size() { return rows.size(); }
}
