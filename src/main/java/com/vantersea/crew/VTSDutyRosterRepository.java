package com.vantersea.crew;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for DutyRoster with the SQL it would run against vts_duty_roster. */
public final class VTSDutyRosterRepository {
    static final String INSERT_DUTY_ROSTER = "INSERT INTO vts_duty_roster (id, status, roster_month, block_hours, reserve_days) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, roster_month, block_hours, reserve_days FROM vts_duty_roster WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_duty_roster WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_duty_roster SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_duty_roster WHERE id = ?";

    private final Map<String, VTSDutyRoster> rows = new LinkedHashMap<>();
    private final VTSCrewAudit audit;

    public VTSDutyRosterRepository(VTSCrewAudit audit) {
        this.audit = audit;
    }

    public void save(VTSDutyRoster rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:dutyroster");
    }

    public VTSDutyRoster find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSDutyRoster> findByRosterMonthAtLeast(long min) { return rows.values().stream().filter(r -> r.rosterMonth() >= min).toList(); }

    public List<VTSDutyRoster> findByBlockHoursBelow(double max) { return rows.values().stream().filter(r -> r.blockHours() < max).toList(); }

    public List<VTSDutyRoster> findByReserveDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.reserveDays() >= min).toList(); }

    public int size() { return rows.size(); }
}
