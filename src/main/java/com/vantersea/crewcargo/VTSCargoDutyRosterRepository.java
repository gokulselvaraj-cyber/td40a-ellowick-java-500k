package com.vantersea.crewcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoDutyRoster with the SQL it would run against vts_cargo_duty_roster. */
public final class VTSCargoDutyRosterRepository {
    static final String INSERT_CARGO_DUTY_ROSTER = "INSERT INTO vts_cargo_duty_roster (id, status, roster_month, block_hours) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, roster_month, block_hours FROM vts_cargo_duty_roster WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_duty_roster WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_duty_roster SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_duty_roster WHERE id = ?";

    private final Map<String, VTSCargoDutyRoster> rows = new LinkedHashMap<>();
    private final VTSCrewcargoAudit audit;

    public VTSCargoDutyRosterRepository(VTSCrewcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoDutyRoster rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargodutyroster");
    }

    public VTSCargoDutyRoster find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoDutyRoster> findByRosterMonthAtLeast(long min) { return rows.values().stream().filter(r -> r.rosterMonth() >= min).toList(); }

    public List<VTSCargoDutyRoster> findByBlockHoursBelow(double max) { return rows.values().stream().filter(r -> r.blockHours() < max).toList(); }

    public int size() { return rows.size(); }
}
