package com.vantersea.turnaround;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for TurnaroundTask with the SQL it would run against vts_turnaround_task. */
public final class VTSTurnaroundTaskRepository {
    static final String INSERT_TURNAROUND_TASK = "INSERT INTO vts_turnaround_task (id, status, task_code, target_min, crew_needed) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, task_code, target_min, crew_needed FROM vts_turnaround_task WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_turnaround_task WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_turnaround_task SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_turnaround_task WHERE id = ?";

    private final Map<String, VTSTurnaroundTask> rows = new LinkedHashMap<>();
    private final VTSTurnaroundAudit audit;

    public VTSTurnaroundTaskRepository(VTSTurnaroundAudit audit) {
        this.audit = audit;
    }

    public void save(VTSTurnaroundTask rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:turnaroundtask");
    }

    public VTSTurnaroundTask find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSTurnaroundTask> findByTaskCode(String value) { return rows.values().stream().filter(r -> r.taskCode().equals(value)).toList(); }

    public List<VTSTurnaroundTask> findByTargetMinAtLeast(long min) { return rows.values().stream().filter(r -> r.targetMin() >= min).toList(); }

    public List<VTSTurnaroundTask> findByCrewNeededAtLeast(long min) { return rows.values().stream().filter(r -> r.crewNeeded() >= min).toList(); }

    public int size() { return rows.size(); }
}
