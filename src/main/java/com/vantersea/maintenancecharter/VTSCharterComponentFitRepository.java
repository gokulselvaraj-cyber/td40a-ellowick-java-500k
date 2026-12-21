package com.vantersea.maintenancecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterComponentFit with the SQL it would run against vts_charter_component_fit. */
public final class VTSCharterComponentFitRepository {
    static final String INSERT_CHARTER_COMPONENT_FIT = "INSERT INTO vts_charter_component_fit (id, status, part_no, cycle_limit) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, part_no, cycle_limit FROM vts_charter_component_fit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_component_fit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_component_fit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_component_fit WHERE id = ?";

    private final Map<String, VTSCharterComponentFit> rows = new LinkedHashMap<>();
    private final VTSMaintenancecharterAudit audit;

    public VTSCharterComponentFitRepository(VTSMaintenancecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterComponentFit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercomponentfit");
    }

    public VTSCharterComponentFit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterComponentFit> findByPartNo(String value) { return rows.values().stream().filter(r -> r.partNo().equals(value)).toList(); }

    public List<VTSCharterComponentFit> findByCycleLimitAtLeast(long min) { return rows.values().stream().filter(r -> r.cycleLimit() >= min).toList(); }

    public int size() { return rows.size(); }
}
