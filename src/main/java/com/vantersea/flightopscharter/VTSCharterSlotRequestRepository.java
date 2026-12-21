package com.vantersea.flightopscharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterSlotRequest with the SQL it would run against vts_charter_slot_request. */
public final class VTSCharterSlotRequestRepository {
    static final String INSERT_CHARTER_SLOT_REQUEST = "INSERT INTO vts_charter_slot_request (id, status, airport_code, slot_window_min) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, airport_code, slot_window_min FROM vts_charter_slot_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_slot_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_slot_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_slot_request WHERE id = ?";

    private final Map<String, VTSCharterSlotRequest> rows = new LinkedHashMap<>();
    private final VTSFlightopscharterAudit audit;

    public VTSCharterSlotRequestRepository(VTSFlightopscharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterSlotRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterslotrequest");
    }

    public VTSCharterSlotRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterSlotRequest> findByAirportCode(String value) { return rows.values().stream().filter(r -> r.airportCode().equals(value)).toList(); }

    public List<VTSCharterSlotRequest> findBySlotWindowMinAtLeast(long min) { return rows.values().stream().filter(r -> r.slotWindowMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
