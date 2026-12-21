package com.vantersea.loungecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoComplaintCase with the SQL it would run against vts_cargo_complaint_case. */
public final class VTSCargoComplaintCaseRepository {
    static final String INSERT_CARGO_COMPLAINT_CASE = "INSERT INTO vts_cargo_complaint_case (id, status, channel, age_days, goodwill) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, channel, age_days, goodwill FROM vts_cargo_complaint_case WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_complaint_case WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_complaint_case SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_complaint_case WHERE id = ?";

    private final Map<String, VTSCargoComplaintCase> rows = new LinkedHashMap<>();
    private final VTSLoungecargoAudit audit;

    public VTSCargoComplaintCaseRepository(VTSLoungecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoComplaintCase rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargocomplaintcase");
    }

    public VTSCargoComplaintCase find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoComplaintCase> findByChannel(String value) { return rows.values().stream().filter(r -> r.channel().equals(value)).toList(); }

    public List<VTSCargoComplaintCase> findByAgeDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.ageDays() >= min).toList(); }

    public List<VTSCargoComplaintCase> findByGoodwillAtLeast(long min) { return rows.values().stream().filter(r -> r.goodwill() >= min).toList(); }

    public int size() { return rows.size(); }
}
