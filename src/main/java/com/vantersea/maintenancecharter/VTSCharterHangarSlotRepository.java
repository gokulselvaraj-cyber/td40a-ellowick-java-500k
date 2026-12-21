package com.vantersea.maintenancecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterHangarSlot with the SQL it would run against vts_charter_hangar_slot. */
public final class VTSCharterHangarSlotRepository {
    static final String INSERT_CHARTER_HANGAR_SLOT = "INSERT INTO vts_charter_hangar_slot (id, status, bay_no, power_cart, dock_hours) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, bay_no, power_cart, dock_hours FROM vts_charter_hangar_slot WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_hangar_slot WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_hangar_slot SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_hangar_slot WHERE id = ?";

    private final Map<String, VTSCharterHangarSlot> rows = new LinkedHashMap<>();
    private final VTSMaintenancecharterAudit audit;

    public VTSCharterHangarSlotRepository(VTSMaintenancecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterHangarSlot rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterhangarslot");
    }

    public VTSCharterHangarSlot find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterHangarSlot> findByBayNoAtLeast(long min) { return rows.values().stream().filter(r -> r.bayNo() >= min).toList(); }

    public List<VTSCharterHangarSlot> findWithPowerCart() { return rows.values().stream().filter(r -> r.powerCart()).toList(); }

    public List<VTSCharterHangarSlot> findByDockHoursAtLeast(long min) { return rows.values().stream().filter(r -> r.dockHours() >= min).toList(); }

    public int size() { return rows.size(); }
}
