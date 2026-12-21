package com.vantersea.maintenancecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoEngineRun with the SQL it would run against vts_cargo_engine_run. */
public final class VTSCargoEngineRunRepository {
    static final String INSERT_CARGO_ENGINE_RUN = "INSERT INTO vts_cargo_engine_run (id, status, egt_margin, fuel_flow) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, egt_margin, fuel_flow FROM vts_cargo_engine_run WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_engine_run WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_engine_run SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_engine_run WHERE id = ?";

    private final Map<String, VTSCargoEngineRun> rows = new LinkedHashMap<>();
    private final VTSMaintenancecargoAudit audit;

    public VTSCargoEngineRunRepository(VTSMaintenancecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoEngineRun rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoenginerun");
    }

    public VTSCargoEngineRun find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoEngineRun> findByEgtMarginBelow(double max) { return rows.values().stream().filter(r -> r.egtMargin() < max).toList(); }

    public List<VTSCargoEngineRun> findByFuelFlowBelow(double max) { return rows.values().stream().filter(r -> r.fuelFlow() < max).toList(); }

    public int size() { return rows.size(); }
}
