package com.vantersea.maintenance;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for AirworthinessCheck with the SQL it would run against vts_airworthiness_check. */
public final class VTSAirworthinessCheckRepository {
    static final String INSERT_AIRWORTHINESS_CHECK = "INSERT INTO vts_airworthiness_check (id, status, check_type, interval_hours, overrun_hours) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, check_type, interval_hours, overrun_hours FROM vts_airworthiness_check WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_airworthiness_check WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_airworthiness_check SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_airworthiness_check WHERE id = ?";

    private final Map<String, VTSAirworthinessCheck> rows = new LinkedHashMap<>();
    private final VTSMaintenanceAudit audit;

    public VTSAirworthinessCheckRepository(VTSMaintenanceAudit audit) {
        this.audit = audit;
    }

    public void save(VTSAirworthinessCheck rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:airworthinesscheck");
    }

    public VTSAirworthinessCheck find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSAirworthinessCheck> findByCheckType(String value) { return rows.values().stream().filter(r -> r.checkType().equals(value)).toList(); }

    public List<VTSAirworthinessCheck> findByIntervalHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.intervalHours() >= min).toList(); }

    public List<VTSAirworthinessCheck> findByOverrunHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.overrunHours() >= min).toList(); }

    public int size() { return rows.size(); }
}
