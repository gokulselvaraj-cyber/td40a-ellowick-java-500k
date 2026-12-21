package com.vantersea.maintenancecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoHangarSlot with the SQL it would run against vts_cargo_hangar_slot. */
public final class VTSCargoHangarSlotRepository {
    static final String INSERT_CARGO_HANGAR_SLOT = "INSERT INTO vts_cargo_hangar_slot (id, status, power_cart, dock_hours, bay_no) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, power_cart, dock_hours, bay_no FROM vts_cargo_hangar_slot WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_hangar_slot WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_hangar_slot SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_hangar_slot WHERE id = ?";

    private final Map<String, VTSCargoHangarSlot> rows = new LinkedHashMap<>();
    private final VTSMaintenancecargoAudit audit;

    public VTSCargoHangarSlotRepository(VTSMaintenancecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoHangarSlot rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargohangarslot");
    }

    public VTSCargoHangarSlot find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoHangarSlot> findWithPowerCart() { return rows.values().stream().filter(r -> r.powerCart()).toList(); }

    public List<VTSCargoHangarSlot> findByDockHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.dockHours() >= min).toList(); }

    public List<VTSCargoHangarSlot> findByBayNoAtLeast(long min) { return rows.values().stream().filter(r -> r.bayNo() >= min).toList(); }

    public int size() { return rows.size(); }
}
