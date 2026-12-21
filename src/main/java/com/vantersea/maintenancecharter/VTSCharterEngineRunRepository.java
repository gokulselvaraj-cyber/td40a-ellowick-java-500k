package com.vantersea.maintenancecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterEngineRun with the SQL it would run against vts_charter_engine_run. */
public final class VTSCharterEngineRunRepository {
    static final String INSERT_CHARTER_ENGINE_RUN = "INSERT INTO vts_charter_engine_run (id, status, vibration, egt_margin, fuel_flow) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, vibration, egt_margin, fuel_flow FROM vts_charter_engine_run WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_engine_run WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_engine_run SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_engine_run WHERE id = ?";

    private final Map<String, VTSCharterEngineRun> rows = new LinkedHashMap<>();
    private final VTSMaintenancecharterAudit audit;

    public VTSCharterEngineRunRepository(VTSMaintenancecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterEngineRun rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterenginerun");
    }

    public VTSCharterEngineRun find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterEngineRun> findByVibrationBelow(double max) { return rows.values().stream().filter(r -> r.vibration() < max).toList(); }

    public List<VTSCharterEngineRun> findByEgtMarginBelow(double max) { return rows.values().stream().filter(r -> r.egtMargin() < max).toList(); }

    public List<VTSCharterEngineRun> findByFuelFlowBelow(double max) { return rows.values().stream().filter(r -> r.fuelFlow() < max).toList(); }

    public int size() { return rows.size(); }
}
