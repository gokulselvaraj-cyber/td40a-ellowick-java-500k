package com.vantersea.maintenance;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for HangarSlot with the SQL it would run against vts_hangar_slot. */
public final class VTSHangarSlotRepository {
    static final String INSERT_HANGAR_SLOT = "INSERT INTO vts_hangar_slot (id, status, bay_no, dock_hours, power_cart) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, bay_no, dock_hours, power_cart FROM vts_hangar_slot WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_hangar_slot WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_hangar_slot SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_hangar_slot WHERE id = ?";

    private final Map<String, VTSHangarSlot> rows = new LinkedHashMap<>();
    private final VTSMaintenanceAudit audit;

    public VTSHangarSlotRepository(VTSMaintenanceAudit audit) {
        this.audit = audit;
    }

    public void save(VTSHangarSlot rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:hangarslot");
    }

    public VTSHangarSlot find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSHangarSlot> findByBayNoAtLeast(long min) { return rows.values().stream().filter(r -> r.bayNo() >= min).toList(); }

    public List<VTSHangarSlot> findByDockHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.dockHours() >= min).toList(); }

    public List<VTSHangarSlot> findWithPowerCart() { return rows.values().stream().filter(r -> r.powerCart()).toList(); }

    public int size() { return rows.size(); }
}
