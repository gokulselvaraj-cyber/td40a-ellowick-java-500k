package com.vantersea.maintenancecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoAirworthinessCheck with the SQL it would run against vts_cargo_airworthiness_check. */
public final class VTSCargoAirworthinessCheckRepository {
    static final String INSERT_CARGO_AIRWORTHINESS_CHECK = "INSERT INTO vts_cargo_airworthiness_check (id, status, interval_hours, check_type, overrun_hours) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, interval_hours, check_type, overrun_hours FROM vts_cargo_airworthiness_check WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_airworthiness_check WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_airworthiness_check SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_airworthiness_check WHERE id = ?";

    private final Map<String, VTSCargoAirworthinessCheck> rows = new LinkedHashMap<>();
    private final VTSMaintenancecargoAudit audit;

    public VTSCargoAirworthinessCheckRepository(VTSMaintenancecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoAirworthinessCheck rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoairworthinesscheck");
    }

    public VTSCargoAirworthinessCheck find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoAirworthinessCheck> findByIntervalHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.intervalHours() >= min).toList(); }

    public List<VTSCargoAirworthinessCheck> findByCheckType(String value) { return rows.values().stream().filter(r -> r.checkType().equals(value)).toList(); }

    public List<VTSCargoAirworthinessCheck> findByOverrunHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.overrunHours() >= min).toList(); }

    public int size() { return rows.size(); }
}
