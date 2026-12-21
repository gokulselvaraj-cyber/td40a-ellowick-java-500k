package com.vantersea.maintenance;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for ComponentFit with the SQL it would run against vts_component_fit. */
public final class VTSComponentFitRepository {
    static final String INSERT_COMPONENT_FIT = "INSERT INTO vts_component_fit (id, status, part_no, cycles_used, cycle_limit) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, part_no, cycles_used, cycle_limit FROM vts_component_fit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_component_fit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_component_fit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_component_fit WHERE id = ?";

    private final Map<String, VTSComponentFit> rows = new LinkedHashMap<>();
    private final VTSMaintenanceAudit audit;

    public VTSComponentFitRepository(VTSMaintenanceAudit audit) {
        this.audit = audit;
    }

    public void save(VTSComponentFit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:componentfit");
    }

    public VTSComponentFit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSComponentFit> findByPartNo(String value) { return rows.values().stream().filter(r -> r.partNo().equals(value)).toList(); }

    public List<VTSComponentFit> findByCyclesUsedAtLeast(long min) { return rows.values().stream().filter(r -> r.cyclesUsed() >= min).toList(); }

    public List<VTSComponentFit> findByCycleLimitAtLeast(long min) { return rows.values().stream().filter(r -> r.cycleLimit() >= min).toList(); }

    public int size() { return rows.size(); }
}
