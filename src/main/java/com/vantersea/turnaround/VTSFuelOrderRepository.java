package com.vantersea.turnaround;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for FuelOrder with the SQL it would run against vts_fuel_order. */
public final class VTSFuelOrderRepository {
    static final String INSERT_FUEL_ORDER = "INSERT INTO vts_fuel_order (id, status, uplift_litres, density, truck_id) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, uplift_litres, density, truck_id FROM vts_fuel_order WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_fuel_order WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_fuel_order SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_fuel_order WHERE id = ?";

    private final Map<String, VTSFuelOrder> rows = new LinkedHashMap<>();
    private final VTSTurnaroundAudit audit;

    public VTSFuelOrderRepository(VTSTurnaroundAudit audit) {
        this.audit = audit;
    }

    public void save(VTSFuelOrder rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:fuelorder");
    }

    public VTSFuelOrder find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSFuelOrder> findByUpliftLitresAtLeast(long min) { return rows.values().stream().filter(r -> r.upliftLitres() >= min).toList(); }

    public List<VTSFuelOrder> findByDensityBelow(double max) { return rows.values().stream().filter(r -> r.density() < max).toList(); }

    public List<VTSFuelOrder> findByTruckId(String value) { return rows.values().stream().filter(r -> r.truckId().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
