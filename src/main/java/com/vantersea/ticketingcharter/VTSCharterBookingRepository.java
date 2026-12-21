package com.vantersea.ticketingcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterBooking with the SQL it would run against vts_charter_booking. */
public final class VTSCharterBookingRepository {
    static final String INSERT_CHARTER_BOOKING = "INSERT INTO vts_charter_booking (id, status, record_locator, passengers, fare_total) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, record_locator, passengers, fare_total FROM vts_charter_booking WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_booking WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_booking SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_booking WHERE id = ?";

    private final Map<String, VTSCharterBooking> rows = new LinkedHashMap<>();
    private final VTSTicketingcharterAudit audit;

    public VTSCharterBookingRepository(VTSTicketingcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterBooking rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterbooking");
    }

    public VTSCharterBooking find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterBooking> findByRecordLocator(String value) { return rows.values().stream().filter(r -> r.recordLocator().equals(value)).toList(); }

    public List<VTSCharterBooking> findByPassengersAtLeast(long min) { return rows.values().stream().filter(r -> r.passengers() >= min).toList(); }

    public List<VTSCharterBooking> findByFareTotalAtLeast(long min) { return rows.values().stream().filter(r -> r.fareTotal() >= min).toList(); }

    public int size() { return rows.size(); }
}
