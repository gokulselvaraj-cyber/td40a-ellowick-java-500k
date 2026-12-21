package com.vantersea.flightopscargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoSlotRequest with the SQL it would run against vts_cargo_slot_request. */
public final class VTSCargoSlotRequestRepository {
    static final String INSERT_CARGO_SLOT_REQUEST = "INSERT INTO vts_cargo_slot_request (id, status, priority, airport_code) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, priority, airport_code FROM vts_cargo_slot_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_slot_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_slot_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_slot_request WHERE id = ?";

    private final Map<String, VTSCargoSlotRequest> rows = new LinkedHashMap<>();
    private final VTSFlightopscargoAudit audit;

    public VTSCargoSlotRequestRepository(VTSFlightopscargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoSlotRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoslotrequest");
    }

    public VTSCargoSlotRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoSlotRequest> findByPriorityAtLeast(long min) { return rows.values().stream().filter(r -> r.priority() >= min).toList(); }

    public List<VTSCargoSlotRequest> findByAirportCode(String value) { return rows.values().stream().filter(r -> r.airportCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
