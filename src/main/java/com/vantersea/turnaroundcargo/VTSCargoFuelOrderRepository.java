package com.vantersea.turnaroundcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoFuelOrder with the SQL it would run against vts_cargo_fuel_order. */
public final class VTSCargoFuelOrderRepository {
    static final String INSERT_CARGO_FUEL_ORDER = "INSERT INTO vts_cargo_fuel_order (id, status, uplift_litres, truck_id, density) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, uplift_litres, truck_id, density FROM vts_cargo_fuel_order WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_fuel_order WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_fuel_order SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_fuel_order WHERE id = ?";

    private final Map<String, VTSCargoFuelOrder> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcargoAudit audit;

    public VTSCargoFuelOrderRepository(VTSTurnaroundcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoFuelOrder rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargofuelorder");
    }

    public VTSCargoFuelOrder find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoFuelOrder> findByUpliftLitresAtLeast(long min) { return rows.values().stream().filter(r -> r.upliftLitres() >= min).toList(); }

    public List<VTSCargoFuelOrder> findByTruckId(String value) { return rows.values().stream().filter(r -> r.truckId().equals(value)).toList(); }

    public List<VTSCargoFuelOrder> findByDensityBelow(double max) { return rows.values().stream().filter(r -> r.density() < max).toList(); }

    public int size() { return rows.size(); }
}
