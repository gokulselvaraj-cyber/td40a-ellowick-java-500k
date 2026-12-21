package com.vantersea.turnaroundcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterTurnaroundTask with the SQL it would run against vts_charter_turnaround_task. */
public final class VTSCharterTurnaroundTaskRepository {
    static final String INSERT_CHARTER_TURNAROUND_TASK = "INSERT INTO vts_charter_turnaround_task (id, status, crew_needed, target_min, task_code) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, crew_needed, target_min, task_code FROM vts_charter_turnaround_task WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_turnaround_task WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_turnaround_task SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_turnaround_task WHERE id = ?";

    private final Map<String, VTSCharterTurnaroundTask> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcharterAudit audit;

    public VTSCharterTurnaroundTaskRepository(VTSTurnaroundcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterTurnaroundTask rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterturnaroundtask");
    }

    public VTSCharterTurnaroundTask find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterTurnaroundTask> findByCrewNeededAtLeast(long min) { return rows.values().stream().filter(r -> r.crewNeeded() >= min).toList(); }

    public List<VTSCharterTurnaroundTask> findByTargetMinAtLeast(long min) { return rows.values().stream().filter(r -> r.targetMin() >= min).toList(); }

    public List<VTSCharterTurnaroundTask> findByTaskCode(String value) { return rows.values().stream().filter(r -> r.taskCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
