package com.vantersea.loungecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterComplaintCase with the SQL it would run against vts_charter_complaint_case. */
public final class VTSCharterComplaintCaseRepository {
    static final String INSERT_CHARTER_COMPLAINT_CASE = "INSERT INTO vts_charter_complaint_case (id, status, channel, age_days) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, channel, age_days FROM vts_charter_complaint_case WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_complaint_case WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_complaint_case SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_complaint_case WHERE id = ?";

    private final Map<String, VTSCharterComplaintCase> rows = new LinkedHashMap<>();
    private final VTSLoungecharterAudit audit;

    public VTSCharterComplaintCaseRepository(VTSLoungecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterComplaintCase rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercomplaintcase");
    }

    public VTSCharterComplaintCase find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterComplaintCase> findByChannel(String value) { return rows.values().stream().filter(r -> r.channel().equals(value)).toList(); }

    public List<VTSCharterComplaintCase> findByAgeDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.ageDays() >= min).toList(); }

    public int size() { return rows.size(); }
}
