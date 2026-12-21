package com.vantersea.turnaround;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for DeicingJob with the SQL it would run against vts_deicing_job. */
public final class VTSDeicingJobRepository {
    static final String INSERT_DEICING_JOB = "INSERT INTO vts_deicing_job (id, status, fluid_litres, outside_temp_c, holdover_min) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, fluid_litres, outside_temp_c, holdover_min FROM vts_deicing_job WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_deicing_job WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_deicing_job SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_deicing_job WHERE id = ?";

    private final Map<String, VTSDeicingJob> rows = new LinkedHashMap<>();
    private final VTSTurnaroundAudit audit;

    public VTSDeicingJobRepository(VTSTurnaroundAudit audit) {
        this.audit = audit;
    }

    public void save(VTSDeicingJob rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:deicingjob");
    }

    public VTSDeicingJob find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSDeicingJob> findByFluidLitresAtLeast(long min) { return rows.values().stream().filter(r -> r.fluidLitres() >= min).toList(); }

    public List<VTSDeicingJob> findByOutsideTempCAtLeast(long min) { return rows.values().stream().filter(r -> r.outsideTempC() >= min).toList(); }

    public List<VTSDeicingJob> findByHoldoverMinAtLeast(long min) { return rows.values().stream().filter(r -> r.holdoverMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
