package com.vantersea.maintenancecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterDefectReport with the SQL it would run against vts_charter_defect_report. */
public final class VTSCharterDefectReportRepository {
    static final String INSERT_CHARTER_DEFECT_REPORT = "INSERT INTO vts_charter_defect_report (id, status, recurrence, ata_chapter, severity) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, recurrence, ata_chapter, severity FROM vts_charter_defect_report WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_defect_report WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_defect_report SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_defect_report WHERE id = ?";

    private final Map<String, VTSCharterDefectReport> rows = new LinkedHashMap<>();
    private final VTSMaintenancecharterAudit audit;

    public VTSCharterDefectReportRepository(VTSMaintenancecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterDefectReport rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterdefectreport");
    }

    public VTSCharterDefectReport find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterDefectReport> findByRecurrenceAtLeast(long min) { return rows.values().stream().filter(r -> r.recurrence() >= min).toList(); }

    public List<VTSCharterDefectReport> findByAtaChapterAtLeast(long min) { return rows.values().stream().filter(r -> r.ataChapter() >= min).toList(); }

    public List<VTSCharterDefectReport> findBySeverityAtLeast(long min) { return rows.values().stream().filter(r -> r.severity() >= min).toList(); }

    public int size() { return rows.size(); }
}
