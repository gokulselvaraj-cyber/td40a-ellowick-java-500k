package com.vantersea.baggagecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoScreeningScan with the SQL it would run against vts_cargo_screening_scan. */
public final class VTSCargoScreeningScanRepository {
    static final String INSERT_CARGO_SCREENING_SCAN = "INSERT INTO vts_cargo_screening_scan (id, status, scan_ms, alarm_count, lane) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, scan_ms, alarm_count, lane FROM vts_cargo_screening_scan WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_screening_scan WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_screening_scan SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_screening_scan WHERE id = ?";

    private final Map<String, VTSCargoScreeningScan> rows = new LinkedHashMap<>();
    private final VTSBaggagecargoAudit audit;

    public VTSCargoScreeningScanRepository(VTSBaggagecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoScreeningScan rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoscreeningscan");
    }

    public VTSCargoScreeningScan find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoScreeningScan> findByScanMsAtLeast(long min) { return rows.values().stream().filter(r -> r.scanMs() >= min).toList(); }

    public List<VTSCargoScreeningScan> findByAlarmCountAtLeast(long min) { return rows.values().stream().filter(r -> r.alarmCount() >= min).toList(); }

    public List<VTSCargoScreeningScan> findByLaneAtLeast(long min) { return rows.values().stream().filter(r -> r.lane() >= min).toList(); }

    public int size() { return rows.size(); }
}
