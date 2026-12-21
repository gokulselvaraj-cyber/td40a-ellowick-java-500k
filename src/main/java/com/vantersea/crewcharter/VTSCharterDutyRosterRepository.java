package com.vantersea.crewcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterDutyRoster with the SQL it would run against vts_charter_duty_roster. */
public final class VTSCharterDutyRosterRepository {
    static final String INSERT_CHARTER_DUTY_ROSTER = "INSERT INTO vts_charter_duty_roster (id, status, block_hours, roster_month) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, block_hours, roster_month FROM vts_charter_duty_roster WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_duty_roster WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_duty_roster SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_duty_roster WHERE id = ?";

    private final Map<String, VTSCharterDutyRoster> rows = new LinkedHashMap<>();
    private final VTSCrewcharterAudit audit;

    public VTSCharterDutyRosterRepository(VTSCrewcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterDutyRoster rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterdutyroster");
    }

    public VTSCharterDutyRoster find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterDutyRoster> findByBlockHoursBelow(double max) { return rows.values().stream().filter(r -> r.blockHours() < max).toList(); }

    public List<VTSCharterDutyRoster> findByRosterMonthAtLeast(long min) { return rows.values().stream().filter(r -> r.rosterMonth() >= min).toList(); }

    public int size() { return rows.size(); }
}
