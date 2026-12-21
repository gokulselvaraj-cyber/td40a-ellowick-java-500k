package com.vantersea.revenuecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterYieldTarget with the SQL it would run against vts_charter_yield_target. */
public final class VTSCharterYieldTargetRepository {
    static final String INSERT_CHARTER_YIELD_TARGET = "INSERT INTO vts_charter_yield_target (id, status, floor_fare, horizon_days) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, floor_fare, horizon_days FROM vts_charter_yield_target WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_yield_target WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_yield_target SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_yield_target WHERE id = ?";

    private final Map<String, VTSCharterYieldTarget> rows = new LinkedHashMap<>();
    private final VTSRevenuecharterAudit audit;

    public VTSCharterYieldTargetRepository(VTSRevenuecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterYieldTarget rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charteryieldtarget");
    }

    public VTSCharterYieldTarget find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterYieldTarget> findByFloorFareAtLeast(long min) { return rows.values().stream().filter(r -> r.floorFare() >= min).toList(); }

    public List<VTSCharterYieldTarget> findByHorizonDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.horizonDays() >= min).toList(); }

    public int size() { return rows.size(); }
}
