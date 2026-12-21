package com.vantersea.baggagecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterLostReport with the SQL it would run against vts_charter_lost_report. */
public final class VTSCharterLostReportRepository {
    static final String INSERT_CHARTER_LOST_REPORT = "INSERT INTO vts_charter_lost_report (id, status, value_claim, lost_days) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, value_claim, lost_days FROM vts_charter_lost_report WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_lost_report WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_lost_report SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_lost_report WHERE id = ?";

    private final Map<String, VTSCharterLostReport> rows = new LinkedHashMap<>();
    private final VTSBaggagecharterAudit audit;

    public VTSCharterLostReportRepository(VTSBaggagecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterLostReport rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterlostreport");
    }

    public VTSCharterLostReport find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterLostReport> findByValueClaimAtLeast(long min) { return rows.values().stream().filter(r -> r.valueClaim() >= min).toList(); }

    public List<VTSCharterLostReport> findByLostDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.lostDays() >= min).toList(); }

    public int size() { return rows.size(); }
}
