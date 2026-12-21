package com.vantersea.ticketing;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for SeatMap with the SQL it would run against vts_seat_map. */
public final class VTSSeatMapRepository {
    static final String INSERT_SEAT_MAP = "INSERT INTO vts_seat_map (id, status, row_count, blocked_seats, layout) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, row_count, blocked_seats, layout FROM vts_seat_map WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_seat_map WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_seat_map SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_seat_map WHERE id = ?";

    private final Map<String, VTSSeatMap> rows = new LinkedHashMap<>();
    private final VTSTicketingAudit audit;

    public VTSSeatMapRepository(VTSTicketingAudit audit) {
        this.audit = audit;
    }

    public void save(VTSSeatMap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:seatmap");
    }

    public VTSSeatMap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSSeatMap> findByRowCountAtLeast(long min) { return rows.values().stream().filter(r -> r.rowCount() >= min).toList(); }

    public List<VTSSeatMap> findByBlockedSeatsAtLeast(long min) { return rows.values().stream().filter(r -> r.blockedSeats() >= min).toList(); }

    public List<VTSSeatMap> findByLayout(String value) { return rows.values().stream().filter(r -> r.layout().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
