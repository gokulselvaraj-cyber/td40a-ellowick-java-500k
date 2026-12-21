package com.vantersea.turnaroundcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoDeicingJob with the SQL it would run against vts_cargo_deicing_job. */
public final class VTSCargoDeicingJobRepository {
    static final String INSERT_CARGO_DEICING_JOB = "INSERT INTO vts_cargo_deicing_job (id, status, outside_temp_c, fluid_litres, holdover_min) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, outside_temp_c, fluid_litres, holdover_min FROM vts_cargo_deicing_job WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_deicing_job WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_deicing_job SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_deicing_job WHERE id = ?";

    private final Map<String, VTSCargoDeicingJob> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcargoAudit audit;

    public VTSCargoDeicingJobRepository(VTSTurnaroundcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoDeicingJob rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargodeicingjob");
    }

    public VTSCargoDeicingJob find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoDeicingJob> findByOutsideTempCAtLeast(long min) { return rows.values().stream().filter(r -> r.outsideTempC() >= min).toList(); }

    public List<VTSCargoDeicingJob> findByFluidLitresAtLeast(long min) { return rows.values().stream().filter(r -> r.fluidLitres() >= min).toList(); }

    public List<VTSCargoDeicingJob> findByHoldoverMinAtLeast(long min) { return rows.values().stream().filter(r -> r.holdoverMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
