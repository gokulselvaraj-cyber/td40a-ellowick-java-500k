package com.vantersea.control;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for DutyLog with the SQL it would run against vts_duty_log. */
public final class VTSDutyLogRepository {
    static final String INSERT_DUTY_LOG = "INSERT INTO vts_duty_log (id, status, shift_no, open_items, escalations) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, shift_no, open_items, escalations FROM vts_duty_log WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_duty_log WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_duty_log SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_duty_log WHERE id = ?";

    private final Map<String, VTSDutyLog> rows = new LinkedHashMap<>();
    private final VTSControlAudit audit;

    public VTSDutyLogRepository(VTSControlAudit audit) {
        this.audit = audit;
    }

    public void save(VTSDutyLog rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:dutylog");
    }

    public VTSDutyLog find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSDutyLog> findByShiftNoAtLeast(long min) { return rows.values().stream().filter(r -> r.shiftNo() >= min).toList(); }

    public List<VTSDutyLog> findByOpenItemsAtLeast(long min) { return rows.values().stream().filter(r -> r.openItems() >= min).toList(); }

    public List<VTSDutyLog> findByEscalationsAtLeast(long min) { return rows.values().stream().filter(r -> r.escalations() >= min).toList(); }

    public int size() { return rows.size(); }
}
