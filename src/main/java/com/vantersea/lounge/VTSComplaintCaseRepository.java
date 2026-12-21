package com.vantersea.lounge;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for ComplaintCase with the SQL it would run against vts_complaint_case. */
public final class VTSComplaintCaseRepository {
    static final String INSERT_COMPLAINT_CASE = "INSERT INTO vts_complaint_case (id, status, channel, age_days, goodwill) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, channel, age_days, goodwill FROM vts_complaint_case WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_complaint_case WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_complaint_case SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_complaint_case WHERE id = ?";

    private final Map<String, VTSComplaintCase> rows = new LinkedHashMap<>();
    private final VTSLoungeAudit audit;

    public VTSComplaintCaseRepository(VTSLoungeAudit audit) {
        this.audit = audit;
    }

    public void save(VTSComplaintCase rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:complaintcase");
    }

    public VTSComplaintCase find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSComplaintCase> findByChannel(String value) { return rows.values().stream().filter(r -> r.channel().equals(value)).toList(); }

    public List<VTSComplaintCase> findByAgeDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.ageDays() >= min).toList(); }

    public List<VTSComplaintCase> findByGoodwillAtLeast(long min) { return rows.values().stream().filter(r -> r.goodwill() >= min).toList(); }

    public int size() { return rows.size(); }
}
