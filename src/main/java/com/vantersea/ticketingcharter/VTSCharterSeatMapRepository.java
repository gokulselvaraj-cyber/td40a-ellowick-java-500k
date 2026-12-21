package com.vantersea.ticketingcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterSeatMap with the SQL it would run against vts_charter_seat_map. */
public final class VTSCharterSeatMapRepository {
    static final String INSERT_CHARTER_SEAT_MAP = "INSERT INTO vts_charter_seat_map (id, status, layout, row_count, blocked_seats) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, layout, row_count, blocked_seats FROM vts_charter_seat_map WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_seat_map WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_seat_map SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_seat_map WHERE id = ?";

    private final Map<String, VTSCharterSeatMap> rows = new LinkedHashMap<>();
    private final VTSTicketingcharterAudit audit;

    public VTSCharterSeatMapRepository(VTSTicketingcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterSeatMap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterseatmap");
    }

    public VTSCharterSeatMap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterSeatMap> findByLayout(String value) { return rows.values().stream().filter(r -> r.layout().equals(value)).toList(); }

    public List<VTSCharterSeatMap> findByRowCountAtLeast(long min) { return rows.values().stream().filter(r -> r.rowCount() >= min).toList(); }

    public List<VTSCharterSeatMap> findByBlockedSeatsAtLeast(long min) { return rows.values().stream().filter(r -> r.blockedSeats() >= min).toList(); }

    public int size() { return rows.size(); }
}
