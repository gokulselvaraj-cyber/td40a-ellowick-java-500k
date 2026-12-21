package com.vantersea.ticketing;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for Booking with the SQL it would run against vts_booking. */
public final class VTSBookingRepository {
    static final String INSERT_BOOKING = "INSERT INTO vts_booking (id, status, record_locator, passengers, fare_total) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, record_locator, passengers, fare_total FROM vts_booking WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_booking WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_booking SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_booking WHERE id = ?";

    private final Map<String, VTSBooking> rows = new LinkedHashMap<>();
    private final VTSTicketingAudit audit;

    public VTSBookingRepository(VTSTicketingAudit audit) {
        this.audit = audit;
    }

    public void save(VTSBooking rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:booking");
    }

    public VTSBooking find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSBooking> findByRecordLocator(String value) { return rows.values().stream().filter(r -> r.recordLocator().equals(value)).toList(); }

    public List<VTSBooking> findByPassengersAtLeast(long min) { return rows.values().stream().filter(r -> r.passengers() >= min).toList(); }

    public List<VTSBooking> findByFareTotalAtLeast(long min) { return rows.values().stream().filter(r -> r.fareTotal() >= min).toList(); }

    public int size() { return rows.size(); }
}
