package com.vantersea.maintenancecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterAirworthinessCheck with the SQL it would run against vts_charter_airworthiness_check. */
public final class VTSCharterAirworthinessCheckRepository {
    static final String INSERT_CHARTER_AIRWORTHINESS_CHECK = "INSERT INTO vts_charter_airworthiness_check (id, status, check_type, interval_hours) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, check_type, interval_hours FROM vts_charter_airworthiness_check WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_airworthiness_check WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_airworthiness_check SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_airworthiness_check WHERE id = ?";

    private final Map<String, VTSCharterAirworthinessCheck> rows = new LinkedHashMap<>();
    private final VTSMaintenancecharterAudit audit;

    public VTSCharterAirworthinessCheckRepository(VTSMaintenancecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterAirworthinessCheck rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterairworthinesscheck");
    }

    public VTSCharterAirworthinessCheck find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterAirworthinessCheck> findByCheckType(String value) { return rows.values().stream().filter(r -> r.checkType().equals(value)).toList(); }

    public List<VTSCharterAirworthinessCheck> findByIntervalHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.intervalHours() >= min).toList(); }

    public int size() { return rows.size(); }
}
