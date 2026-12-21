package com.vantersea.flightopscargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoDelayEvent with the SQL it would run against vts_cargo_delay_event. */
public final class VTSCargoDelayEventRepository {
    static final String INSERT_CARGO_DELAY_EVENT = "INSERT INTO vts_cargo_delay_event (id, status, reason_code, delay_min, compensation_due) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, reason_code, delay_min, compensation_due FROM vts_cargo_delay_event WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_delay_event WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_delay_event SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_delay_event WHERE id = ?";

    private final Map<String, VTSCargoDelayEvent> rows = new LinkedHashMap<>();
    private final VTSFlightopscargoAudit audit;

    public VTSCargoDelayEventRepository(VTSFlightopscargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoDelayEvent rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargodelayevent");
    }

    public VTSCargoDelayEvent find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoDelayEvent> findByReasonCode(String value) { return rows.values().stream().filter(r -> r.reasonCode().equals(value)).toList(); }

    public List<VTSCargoDelayEvent> findByDelayMinAtLeast(long min) { return rows.values().stream().filter(r -> r.delayMin() >= min).toList(); }

    public List<VTSCargoDelayEvent> findByCompensationDueAtLeast(long min) { return rows.values().stream().filter(r -> r.compensationDue() >= min).toList(); }

    public int size() { return rows.size(); }
}
