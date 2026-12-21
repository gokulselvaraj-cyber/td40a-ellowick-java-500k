package com.vantersea.baggagecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterScreeningScan with the SQL it would run against vts_charter_screening_scan. */
public final class VTSCharterScreeningScanRepository {
    static final String INSERT_CHARTER_SCREENING_SCAN = "INSERT INTO vts_charter_screening_scan (id, status, lane, scan_ms) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, lane, scan_ms FROM vts_charter_screening_scan WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_screening_scan WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_screening_scan SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_screening_scan WHERE id = ?";

    private final Map<String, VTSCharterScreeningScan> rows = new LinkedHashMap<>();
    private final VTSBaggagecharterAudit audit;

    public VTSCharterScreeningScanRepository(VTSBaggagecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterScreeningScan rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterscreeningscan");
    }

    public VTSCharterScreeningScan find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterScreeningScan> findByLaneAtLeast(long min) { return rows.values().stream().filter(r -> r.lane() >= min).toList(); }

    public List<VTSCharterScreeningScan> findByScanMsAtLeast(long min) { return rows.values().stream().filter(r -> r.scanMs() >= min).toList(); }

    public int size() { return rows.size(); }
}
