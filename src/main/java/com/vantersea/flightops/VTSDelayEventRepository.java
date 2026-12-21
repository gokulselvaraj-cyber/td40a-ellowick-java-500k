package com.vantersea.flightops;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for DelayEvent with the SQL it would run against vts_delay_event. */
public final class VTSDelayEventRepository {
    static final String INSERT_DELAY_EVENT = "INSERT INTO vts_delay_event (id, status, delay_min, reason_code, compensation_due) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, delay_min, reason_code, compensation_due FROM vts_delay_event WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_delay_event WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_delay_event SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_delay_event WHERE id = ?";

    private final Map<String, VTSDelayEvent> rows = new LinkedHashMap<>();
    private final VTSFlightopsAudit audit;

    public VTSDelayEventRepository(VTSFlightopsAudit audit) {
        this.audit = audit;
    }

    public void save(VTSDelayEvent rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:delayevent");
    }

    public VTSDelayEvent find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSDelayEvent> findByDelayMinAtLeast(long min) { return rows.values().stream().filter(r -> r.delayMin() >= min).toList(); }

    public List<VTSDelayEvent> findByReasonCode(String value) { return rows.values().stream().filter(r -> r.reasonCode().equals(value)).toList(); }

    public List<VTSDelayEvent> findByCompensationDueAtLeast(long min) { return rows.values().stream().filter(r -> r.compensationDue() >= min).toList(); }

    public int size() { return rows.size(); }
}
