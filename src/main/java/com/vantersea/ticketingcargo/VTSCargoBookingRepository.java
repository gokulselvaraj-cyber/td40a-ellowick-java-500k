package com.vantersea.ticketingcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoBooking with the SQL it would run against vts_cargo_booking. */
public final class VTSCargoBookingRepository {
    static final String INSERT_CARGO_BOOKING = "INSERT INTO vts_cargo_booking (id, status, record_locator, passengers) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, record_locator, passengers FROM vts_cargo_booking WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_booking WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_booking SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_booking WHERE id = ?";

    private final Map<String, VTSCargoBooking> rows = new LinkedHashMap<>();
    private final VTSTicketingcargoAudit audit;

    public VTSCargoBookingRepository(VTSTicketingcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoBooking rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargobooking");
    }

    public VTSCargoBooking find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoBooking> findByRecordLocator(String value) { return rows.values().stream().filter(r -> r.recordLocator().equals(value)).toList(); }

    public List<VTSCargoBooking> findByPassengersAtLeast(long min) { return rows.values().stream().filter(r -> r.passengers() >= min).toList(); }

    public int size() { return rows.size(); }
}
