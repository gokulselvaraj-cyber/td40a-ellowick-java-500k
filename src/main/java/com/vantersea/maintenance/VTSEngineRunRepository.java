package com.vantersea.maintenance;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for EngineRun with the SQL it would run against vts_engine_run. */
public final class VTSEngineRunRepository {
    static final String INSERT_ENGINE_RUN = "INSERT INTO vts_engine_run (id, status, egt_margin, fuel_flow, vibration) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, egt_margin, fuel_flow, vibration FROM vts_engine_run WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_engine_run WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_engine_run SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_engine_run WHERE id = ?";

    private final Map<String, VTSEngineRun> rows = new LinkedHashMap<>();
    private final VTSMaintenanceAudit audit;

    public VTSEngineRunRepository(VTSMaintenanceAudit audit) {
        this.audit = audit;
    }

    public void save(VTSEngineRun rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:enginerun");
    }

    public VTSEngineRun find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSEngineRun> findByEgtMarginBelow(double max) { return rows.values().stream().filter(r -> r.egtMargin() < max).toList(); }

    public List<VTSEngineRun> findByFuelFlowBelow(double max) { return rows.values().stream().filter(r -> r.fuelFlow() < max).toList(); }

    public List<VTSEngineRun> findByVibrationBelow(double max) { return rows.values().stream().filter(r -> r.vibration() < max).toList(); }

    public int size() { return rows.size(); }
}
