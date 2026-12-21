package com.vantersea.controlcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoDiversionCase with the SQL it would run against vts_cargo_diversion_case. */
public final class VTSCargoDiversionCaseRepository {
    static final String INSERT_CARGO_DIVERSION_CASE = "INSERT INTO vts_cargo_diversion_case (id, status, extra_cost, extra_minutes, hotel_beds) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, extra_cost, extra_minutes, hotel_beds FROM vts_cargo_diversion_case WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_diversion_case WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_diversion_case SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_diversion_case WHERE id = ?";

    private final Map<String, VTSCargoDiversionCase> rows = new LinkedHashMap<>();
    private final VTSControlcargoAudit audit;

    public VTSCargoDiversionCaseRepository(VTSControlcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoDiversionCase rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargodiversioncase");
    }

    public VTSCargoDiversionCase find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoDiversionCase> findByExtraCostAtLeast(long min) { return rows.values().stream().filter(r -> r.extraCost() >= min).toList(); }

    public List<VTSCargoDiversionCase> findByExtraMinutesAtLeast(long min) { return rows.values().stream().filter(r -> r.extraMinutes() >= min).toList(); }

    public List<VTSCargoDiversionCase> findByHotelBedsAtLeast(long min) { return rows.values().stream().filter(r -> r.hotelBeds() >= min).toList(); }

    public int size() { return rows.size(); }
}
