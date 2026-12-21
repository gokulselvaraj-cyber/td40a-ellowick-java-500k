package com.vantersea.revenue;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for YieldTarget with the SQL it would run against vts_yield_target. */
public final class VTSYieldTargetRepository {
    static final String INSERT_YIELD_TARGET = "INSERT INTO vts_yield_target (id, status, load_factor, floor_fare, horizon_days) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, load_factor, floor_fare, horizon_days FROM vts_yield_target WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_yield_target WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_yield_target SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_yield_target WHERE id = ?";

    private final Map<String, VTSYieldTarget> rows = new LinkedHashMap<>();
    private final VTSRevenueAudit audit;

    public VTSYieldTargetRepository(VTSRevenueAudit audit) {
        this.audit = audit;
    }

    public void save(VTSYieldTarget rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:yieldtarget");
    }

    public VTSYieldTarget find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSYieldTarget> findByLoadFactorAtLeast(long min) { return rows.values().stream().filter(r -> r.loadFactor() >= min).toList(); }

    public List<VTSYieldTarget> findByFloorFareAtLeast(long min) { return rows.values().stream().filter(r -> r.floorFare() >= min).toList(); }

    public List<VTSYieldTarget> findByHorizonDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.horizonDays() >= min).toList(); }

    public int size() { return rows.size(); }
}
