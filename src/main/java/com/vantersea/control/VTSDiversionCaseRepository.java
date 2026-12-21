package com.vantersea.control;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for DiversionCase with the SQL it would run against vts_diversion_case. */
public final class VTSDiversionCaseRepository {
    static final String INSERT_DIVERSION_CASE = "INSERT INTO vts_diversion_case (id, status, extra_minutes, hotel_beds, extra_cost) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, extra_minutes, hotel_beds, extra_cost FROM vts_diversion_case WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_diversion_case WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_diversion_case SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_diversion_case WHERE id = ?";

    private final Map<String, VTSDiversionCase> rows = new LinkedHashMap<>();
    private final VTSControlAudit audit;

    public VTSDiversionCaseRepository(VTSControlAudit audit) {
        this.audit = audit;
    }

    public void save(VTSDiversionCase rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:diversioncase");
    }

    public VTSDiversionCase find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSDiversionCase> findByExtraMinutesAtLeast(long min) { return rows.values().stream().filter(r -> r.extraMinutes() >= min).toList(); }

    public List<VTSDiversionCase> findByHotelBedsAtLeast(long min) { return rows.values().stream().filter(r -> r.hotelBeds() >= min).toList(); }

    public List<VTSDiversionCase> findByExtraCostAtLeast(long min) { return rows.values().stream().filter(r -> r.extraCost() >= min).toList(); }

    public int size() { return rows.size(); }
}
