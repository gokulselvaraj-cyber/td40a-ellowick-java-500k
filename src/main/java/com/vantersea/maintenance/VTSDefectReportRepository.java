package com.vantersea.maintenance;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for DefectReport with the SQL it would run against vts_defect_report. */
public final class VTSDefectReportRepository {
    static final String INSERT_DEFECT_REPORT = "INSERT INTO vts_defect_report (id, status, ata_chapter, severity, recurrence) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, ata_chapter, severity, recurrence FROM vts_defect_report WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_defect_report WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_defect_report SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_defect_report WHERE id = ?";

    private final Map<String, VTSDefectReport> rows = new LinkedHashMap<>();
    private final VTSMaintenanceAudit audit;

    public VTSDefectReportRepository(VTSMaintenanceAudit audit) {
        this.audit = audit;
    }

    public void save(VTSDefectReport rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:defectreport");
    }

    public VTSDefectReport find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSDefectReport> findByAtaChapterAtLeast(long min) { return rows.values().stream().filter(r -> r.ataChapter() >= min).toList(); }

    public List<VTSDefectReport> findBySeverityAtLeast(long min) { return rows.values().stream().filter(r -> r.severity() >= min).toList(); }

    public List<VTSDefectReport> findByRecurrenceAtLeast(long min) { return rows.values().stream().filter(r -> r.recurrence() >= min).toList(); }

    public int size() { return rows.size(); }
}
