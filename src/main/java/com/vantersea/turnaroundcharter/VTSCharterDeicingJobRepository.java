package com.vantersea.turnaroundcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterDeicingJob with the SQL it would run against vts_charter_deicing_job. */
public final class VTSCharterDeicingJobRepository {
    static final String INSERT_CHARTER_DEICING_JOB = "INSERT INTO vts_charter_deicing_job (id, status, fluid_litres, holdover_min, outside_temp_c) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, fluid_litres, holdover_min, outside_temp_c FROM vts_charter_deicing_job WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_deicing_job WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_deicing_job SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_deicing_job WHERE id = ?";

    private final Map<String, VTSCharterDeicingJob> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcharterAudit audit;

    public VTSCharterDeicingJobRepository(VTSTurnaroundcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterDeicingJob rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterdeicingjob");
    }

    public VTSCharterDeicingJob find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterDeicingJob> findByFluidLitresAtLeast(long min) { return rows.values().stream().filter(r -> r.fluidLitres() >= min).toList(); }

    public List<VTSCharterDeicingJob> findByHoldoverMinAtLeast(long min) { return rows.values().stream().filter(r -> r.holdoverMin() >= min).toList(); }

    public List<VTSCharterDeicingJob> findByOutsideTempCAtLeast(long min) { return rows.values().stream().filter(r -> r.outsideTempC() >= min).toList(); }

    public int size() { return rows.size(); }
}
