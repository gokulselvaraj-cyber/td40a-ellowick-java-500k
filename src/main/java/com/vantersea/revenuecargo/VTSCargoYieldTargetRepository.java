package com.vantersea.revenuecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoYieldTarget with the SQL it would run against vts_cargo_yield_target. */
public final class VTSCargoYieldTargetRepository {
    static final String INSERT_CARGO_YIELD_TARGET = "INSERT INTO vts_cargo_yield_target (id, status, load_factor, horizon_days, floor_fare) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, load_factor, horizon_days, floor_fare FROM vts_cargo_yield_target WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_yield_target WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_yield_target SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_yield_target WHERE id = ?";

    private final Map<String, VTSCargoYieldTarget> rows = new LinkedHashMap<>();
    private final VTSRevenuecargoAudit audit;

    public VTSCargoYieldTargetRepository(VTSRevenuecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoYieldTarget rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoyieldtarget");
    }

    public VTSCargoYieldTarget find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoYieldTarget> findByLoadFactorAtLeast(long min) { return rows.values().stream().filter(r -> r.loadFactor() >= min).toList(); }

    public List<VTSCargoYieldTarget> findByHorizonDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.horizonDays() >= min).toList(); }

    public List<VTSCargoYieldTarget> findByFloorFareAtLeast(long min) { return rows.values().stream().filter(r -> r.floorFare() >= min).toList(); }

    public int size() { return rows.size(); }
}
