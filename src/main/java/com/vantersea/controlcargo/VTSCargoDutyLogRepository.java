package com.vantersea.controlcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoDutyLog with the SQL it would run against vts_cargo_duty_log. */
public final class VTSCargoDutyLogRepository {
    static final String INSERT_CARGO_DUTY_LOG = "INSERT INTO vts_cargo_duty_log (id, status, escalations, open_items) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, escalations, open_items FROM vts_cargo_duty_log WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_duty_log WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_duty_log SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_duty_log WHERE id = ?";

    private final Map<String, VTSCargoDutyLog> rows = new LinkedHashMap<>();
    private final VTSControlcargoAudit audit;

    public VTSCargoDutyLogRepository(VTSControlcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoDutyLog rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargodutylog");
    }

    public VTSCargoDutyLog find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoDutyLog> findByEscalationsAtLeast(long min) { return rows.values().stream().filter(r -> r.escalations() >= min).toList(); }

    public List<VTSCargoDutyLog> findByOpenItemsAtLeast(long min) { return rows.values().stream().filter(r -> r.openItems() >= min).toList(); }

    public int size() { return rows.size(); }
}
