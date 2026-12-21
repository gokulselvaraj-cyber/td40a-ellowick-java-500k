package com.vantersea.turnaroundcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoGroundVehicle with the SQL it would run against vts_cargo_ground_vehicle. */
public final class VTSCargoGroundVehicleRepository {
    static final String INSERT_CARGO_GROUND_VEHICLE = "INSERT INTO vts_cargo_ground_vehicle (id, status, fuel_percent, vehicle_no) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, fuel_percent, vehicle_no FROM vts_cargo_ground_vehicle WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_ground_vehicle WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_ground_vehicle SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_ground_vehicle WHERE id = ?";

    private final Map<String, VTSCargoGroundVehicle> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcargoAudit audit;

    public VTSCargoGroundVehicleRepository(VTSTurnaroundcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoGroundVehicle rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargogroundvehicle");
    }

    public VTSCargoGroundVehicle find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoGroundVehicle> findByFuelPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.fuelPercent() >= min).toList(); }

    public List<VTSCargoGroundVehicle> findByVehicleNo(String value) { return rows.values().stream().filter(r -> r.vehicleNo().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
