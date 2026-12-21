package com.vantersea.turnaroundcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterGroundVehicle with the SQL it would run against vts_charter_ground_vehicle. */
public final class VTSCharterGroundVehicleRepository {
    static final String INSERT_CHARTER_GROUND_VEHICLE = "INSERT INTO vts_charter_ground_vehicle (id, status, vehicle_no, fuel_percent, service_hours) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, vehicle_no, fuel_percent, service_hours FROM vts_charter_ground_vehicle WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_ground_vehicle WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_ground_vehicle SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_ground_vehicle WHERE id = ?";

    private final Map<String, VTSCharterGroundVehicle> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcharterAudit audit;

    public VTSCharterGroundVehicleRepository(VTSTurnaroundcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterGroundVehicle rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartergroundvehicle");
    }

    public VTSCharterGroundVehicle find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterGroundVehicle> findByVehicleNo(String value) { return rows.values().stream().filter(r -> r.vehicleNo().equals(value)).toList(); }

    public List<VTSCharterGroundVehicle> findByFuelPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.fuelPercent() >= min).toList(); }

    public List<VTSCharterGroundVehicle> findByServiceHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.serviceHours() >= min).toList(); }

    public int size() { return rows.size(); }
}
