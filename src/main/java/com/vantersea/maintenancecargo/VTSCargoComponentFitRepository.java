package com.vantersea.maintenancecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoComponentFit with the SQL it would run against vts_cargo_component_fit. */
public final class VTSCargoComponentFitRepository {
    static final String INSERT_CARGO_COMPONENT_FIT = "INSERT INTO vts_cargo_component_fit (id, status, cycle_limit, part_no) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, cycle_limit, part_no FROM vts_cargo_component_fit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_component_fit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_component_fit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_component_fit WHERE id = ?";

    private final Map<String, VTSCargoComponentFit> rows = new LinkedHashMap<>();
    private final VTSMaintenancecargoAudit audit;

    public VTSCargoComponentFitRepository(VTSMaintenancecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoComponentFit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargocomponentfit");
    }

    public VTSCargoComponentFit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoComponentFit> findByCycleLimitAtLeast(long min) { return rows.values().stream().filter(r -> r.cycleLimit() >= min).toList(); }

    public List<VTSCargoComponentFit> findByPartNo(String value) { return rows.values().stream().filter(r -> r.partNo().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
