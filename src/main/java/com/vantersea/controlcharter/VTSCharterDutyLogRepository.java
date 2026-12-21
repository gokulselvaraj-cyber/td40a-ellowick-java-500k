package com.vantersea.controlcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterDutyLog with the SQL it would run against vts_charter_duty_log. */
public final class VTSCharterDutyLogRepository {
    static final String INSERT_CHARTER_DUTY_LOG = "INSERT INTO vts_charter_duty_log (id, status, open_items, shift_no, escalations) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, open_items, shift_no, escalations FROM vts_charter_duty_log WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_duty_log WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_duty_log SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_duty_log WHERE id = ?";

    private final Map<String, VTSCharterDutyLog> rows = new LinkedHashMap<>();
    private final VTSControlcharterAudit audit;

    public VTSCharterDutyLogRepository(VTSControlcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterDutyLog rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterdutylog");
    }

    public VTSCharterDutyLog find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterDutyLog> findByOpenItemsAtLeast(long min) { return rows.values().stream().filter(r -> r.openItems() >= min).toList(); }

    public List<VTSCharterDutyLog> findByShiftNoAtLeast(long min) { return rows.values().stream().filter(r -> r.shiftNo() >= min).toList(); }

    public List<VTSCharterDutyLog> findByEscalationsAtLeast(long min) { return rows.values().stream().filter(r -> r.escalations() >= min).toList(); }

    public int size() { return rows.size(); }
}
