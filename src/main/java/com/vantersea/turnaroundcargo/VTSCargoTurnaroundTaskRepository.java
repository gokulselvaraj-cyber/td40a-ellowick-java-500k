package com.vantersea.turnaroundcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoTurnaroundTask with the SQL it would run against vts_cargo_turnaround_task. */
public final class VTSCargoTurnaroundTaskRepository {
    static final String INSERT_CARGO_TURNAROUND_TASK = "INSERT INTO vts_cargo_turnaround_task (id, status, task_code, target_min) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, task_code, target_min FROM vts_cargo_turnaround_task WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_turnaround_task WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_turnaround_task SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_turnaround_task WHERE id = ?";

    private final Map<String, VTSCargoTurnaroundTask> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcargoAudit audit;

    public VTSCargoTurnaroundTaskRepository(VTSTurnaroundcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoTurnaroundTask rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoturnaroundtask");
    }

    public VTSCargoTurnaroundTask find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoTurnaroundTask> findByTaskCode(String value) { return rows.values().stream().filter(r -> r.taskCode().equals(value)).toList(); }

    public List<VTSCargoTurnaroundTask> findByTargetMinAtLeast(long min) { return rows.values().stream().filter(r -> r.targetMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
