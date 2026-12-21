package com.vantersea.baggage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for ScreeningScan with the SQL it would run against vts_screening_scan. */
public final class VTSScreeningScanRepository {
    static final String INSERT_SCREENING_SCAN = "INSERT INTO vts_screening_scan (id, status, alarm_count, scan_ms, lane) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, alarm_count, scan_ms, lane FROM vts_screening_scan WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_screening_scan WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_screening_scan SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_screening_scan WHERE id = ?";

    private final Map<String, VTSScreeningScan> rows = new LinkedHashMap<>();
    private final VTSBaggageAudit audit;

    public VTSScreeningScanRepository(VTSBaggageAudit audit) {
        this.audit = audit;
    }

    public void save(VTSScreeningScan rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:screeningscan");
    }

    public VTSScreeningScan find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSScreeningScan> findByAlarmCountAtLeast(long min) { return rows.values().stream().filter(r -> r.alarmCount() >= min).toList(); }

    public List<VTSScreeningScan> findByScanMsAtLeast(long min) { return rows.values().stream().filter(r -> r.scanMs() >= min).toList(); }

    public List<VTSScreeningScan> findByLaneAtLeast(long min) { return rows.values().stream().filter(r -> r.lane() >= min).toList(); }

    public int size() { return rows.size(); }
}
