package com.vantersea.flightopscharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterDelayEvent with the SQL it would run against vts_charter_delay_event. */
public final class VTSCharterDelayEventRepository {
    static final String INSERT_CHARTER_DELAY_EVENT = "INSERT INTO vts_charter_delay_event (id, status, reason_code, delay_min, compensation_due) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, reason_code, delay_min, compensation_due FROM vts_charter_delay_event WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_delay_event WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_delay_event SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_delay_event WHERE id = ?";

    private final Map<String, VTSCharterDelayEvent> rows = new LinkedHashMap<>();
    private final VTSFlightopscharterAudit audit;

    public VTSCharterDelayEventRepository(VTSFlightopscharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterDelayEvent rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterdelayevent");
    }

    public VTSCharterDelayEvent find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterDelayEvent> findByReasonCode(String value) { return rows.values().stream().filter(r -> r.reasonCode().equals(value)).toList(); }

    public List<VTSCharterDelayEvent> findByDelayMinAtLeast(long min) { return rows.values().stream().filter(r -> r.delayMin() >= min).toList(); }

    public List<VTSCharterDelayEvent> findByCompensationDueAtLeast(long min) { return rows.values().stream().filter(r -> r.compensationDue() >= min).toList(); }

    public int size() { return rows.size(); }
}
