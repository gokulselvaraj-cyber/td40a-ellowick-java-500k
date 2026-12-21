package com.vantersea.controlcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterDiversionCase with the SQL it would run against vts_charter_diversion_case. */
public final class VTSCharterDiversionCaseRepository {
    static final String INSERT_CHARTER_DIVERSION_CASE = "INSERT INTO vts_charter_diversion_case (id, status, hotel_beds, extra_cost, extra_minutes) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, hotel_beds, extra_cost, extra_minutes FROM vts_charter_diversion_case WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_diversion_case WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_diversion_case SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_diversion_case WHERE id = ?";

    private final Map<String, VTSCharterDiversionCase> rows = new LinkedHashMap<>();
    private final VTSControlcharterAudit audit;

    public VTSCharterDiversionCaseRepository(VTSControlcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterDiversionCase rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterdiversioncase");
    }

    public VTSCharterDiversionCase find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterDiversionCase> findByHotelBedsAtLeast(long min) { return rows.values().stream().filter(r -> r.hotelBeds() >= min).toList(); }

    public List<VTSCharterDiversionCase> findByExtraCostAtLeast(long min) { return rows.values().stream().filter(r -> r.extraCost() >= min).toList(); }

    public List<VTSCharterDiversionCase> findByExtraMinutesAtLeast(long min) { return rows.values().stream().filter(r -> r.extraMinutes() >= min).toList(); }

    public int size() { return rows.size(); }
}
