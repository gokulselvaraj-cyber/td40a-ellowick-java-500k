package com.vantersea.flightops;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for SlotRequest with the SQL it would run against vts_slot_request. */
public final class VTSSlotRequestRepository {
    static final String INSERT_SLOT_REQUEST = "INSERT INTO vts_slot_request (id, status, slot_window_min, airport_code, priority) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, slot_window_min, airport_code, priority FROM vts_slot_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_slot_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_slot_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_slot_request WHERE id = ?";

    private final Map<String, VTSSlotRequest> rows = new LinkedHashMap<>();
    private final VTSFlightopsAudit audit;

    public VTSSlotRequestRepository(VTSFlightopsAudit audit) {
        this.audit = audit;
    }

    public void save(VTSSlotRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:slotrequest");
    }

    public VTSSlotRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSSlotRequest> findBySlotWindowMinAtLeast(long min) { return rows.values().stream().filter(r -> r.slotWindowMin() >= min).toList(); }

    public List<VTSSlotRequest> findByAirportCode(String value) { return rows.values().stream().filter(r -> r.airportCode().equals(value)).toList(); }

    public List<VTSSlotRequest> findByPriorityAtLeast(long min) { return rows.values().stream().filter(r -> r.priority() >= min).toList(); }

    public int size() { return rows.size(); }
}
