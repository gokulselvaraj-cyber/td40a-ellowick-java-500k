package com.vantersea.baggagecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoLostReport with the SQL it would run against vts_cargo_lost_report. */
public final class VTSCargoLostReportRepository {
    static final String INSERT_CARGO_LOST_REPORT = "INSERT INTO vts_cargo_lost_report (id, status, description, lost_days, value_claim) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, description, lost_days, value_claim FROM vts_cargo_lost_report WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_lost_report WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_lost_report SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_lost_report WHERE id = ?";

    private final Map<String, VTSCargoLostReport> rows = new LinkedHashMap<>();
    private final VTSBaggagecargoAudit audit;

    public VTSCargoLostReportRepository(VTSBaggagecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoLostReport rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargolostreport");
    }

    public VTSCargoLostReport find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoLostReport> findByDescription(String value) { return rows.values().stream().filter(r -> r.description().equals(value)).toList(); }

    public List<VTSCargoLostReport> findByLostDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.lostDays() >= min).toList(); }

    public List<VTSCargoLostReport> findByValueClaimAtLeast(long min) { return rows.values().stream().filter(r -> r.valueClaim() >= min).toList(); }

    public int size() { return rows.size(); }
}
