package com.vantersea.turnaroundcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterPushbackRequest with the SQL it would run against vts_charter_pushback_request. */
public final class VTSCharterPushbackRequestRepository {
    static final String INSERT_CHARTER_PUSHBACK_REQUEST = "INSERT INTO vts_charter_pushback_request (id, status, heading_deg, towbar_free, push_delay_sec) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, heading_deg, towbar_free, push_delay_sec FROM vts_charter_pushback_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_pushback_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_pushback_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_pushback_request WHERE id = ?";

    private final Map<String, VTSCharterPushbackRequest> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcharterAudit audit;

    public VTSCharterPushbackRequestRepository(VTSTurnaroundcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterPushbackRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterpushbackrequest");
    }

    public VTSCharterPushbackRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterPushbackRequest> findByHeadingDegAtLeast(long min) { return rows.values().stream().filter(r -> r.headingDeg() >= min).toList(); }

    public List<VTSCharterPushbackRequest> findWithTowbarFree() { return rows.values().stream().filter(r -> r.towbarFree()).toList(); }

    public List<VTSCharterPushbackRequest> findByPushDelaySecAtLeast(long min) { return rows.values().stream().filter(r -> r.pushDelaySec() >= min).toList(); }

    public int size() { return rows.size(); }
}
