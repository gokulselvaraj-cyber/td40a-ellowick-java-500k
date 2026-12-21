package com.vantersea.maintenancecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoDefectReport with the SQL it would run against vts_cargo_defect_report. */
public final class VTSCargoDefectReportRepository {
    static final String INSERT_CARGO_DEFECT_REPORT = "INSERT INTO vts_cargo_defect_report (id, status, ata_chapter, recurrence) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, ata_chapter, recurrence FROM vts_cargo_defect_report WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_defect_report WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_defect_report SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_defect_report WHERE id = ?";

    private final Map<String, VTSCargoDefectReport> rows = new LinkedHashMap<>();
    private final VTSMaintenancecargoAudit audit;

    public VTSCargoDefectReportRepository(VTSMaintenancecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoDefectReport rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargodefectreport");
    }

    public VTSCargoDefectReport find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoDefectReport> findByAtaChapterAtLeast(long min) { return rows.values().stream().filter(r -> r.ataChapter() >= min).toList(); }

    public List<VTSCargoDefectReport> findByRecurrenceAtLeast(long min) { return rows.values().stream().filter(r -> r.recurrence() >= min).toList(); }

    public int size() { return rows.size(); }
}
