package com.vantersea.baggage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for LostReport with the SQL it would run against vts_lost_report. */
public final class VTSLostReportRepository {
    static final String INSERT_LOST_REPORT = "INSERT INTO vts_lost_report (id, status, lost_days, value_claim, description) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, lost_days, value_claim, description FROM vts_lost_report WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_lost_report WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_lost_report SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_lost_report WHERE id = ?";

    private final Map<String, VTSLostReport> rows = new LinkedHashMap<>();
    private final VTSBaggageAudit audit;

    public VTSLostReportRepository(VTSBaggageAudit audit) {
        this.audit = audit;
    }

    public void save(VTSLostReport rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:lostreport");
    }

    public VTSLostReport find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSLostReport> findByLostDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.lostDays() >= min).toList(); }

    public List<VTSLostReport> findByValueClaimAtLeast(long min) { return rows.values().stream().filter(r -> r.valueClaim() >= min).toList(); }

    public List<VTSLostReport> findByDescription(String value) { return rows.values().stream().filter(r -> r.description().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
