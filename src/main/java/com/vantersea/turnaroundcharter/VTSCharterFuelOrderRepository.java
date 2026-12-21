package com.vantersea.turnaroundcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterFuelOrder with the SQL it would run against vts_charter_fuel_order. */
public final class VTSCharterFuelOrderRepository {
    static final String INSERT_CHARTER_FUEL_ORDER = "INSERT INTO vts_charter_fuel_order (id, status, truck_id, uplift_litres) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, truck_id, uplift_litres FROM vts_charter_fuel_order WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_fuel_order WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_fuel_order SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_fuel_order WHERE id = ?";

    private final Map<String, VTSCharterFuelOrder> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcharterAudit audit;

    public VTSCharterFuelOrderRepository(VTSTurnaroundcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterFuelOrder rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterfuelorder");
    }

    public VTSCharterFuelOrder find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterFuelOrder> findByTruckId(String value) { return rows.values().stream().filter(r -> r.truckId().equals(value)).toList(); }

    public List<VTSCharterFuelOrder> findByUpliftLitresAtLeast(long min) { return rows.values().stream().filter(r -> r.upliftLitres() >= min).toList(); }

    public int size() { return rows.size(); }
}
