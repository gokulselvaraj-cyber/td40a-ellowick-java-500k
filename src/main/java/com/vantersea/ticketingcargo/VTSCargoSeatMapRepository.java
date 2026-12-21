package com.vantersea.ticketingcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoSeatMap with the SQL it would run against vts_cargo_seat_map. */
public final class VTSCargoSeatMapRepository {
    static final String INSERT_CARGO_SEAT_MAP = "INSERT INTO vts_cargo_seat_map (id, status, layout, row_count) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, layout, row_count FROM vts_cargo_seat_map WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_seat_map WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_seat_map SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_seat_map WHERE id = ?";

    private final Map<String, VTSCargoSeatMap> rows = new LinkedHashMap<>();
    private final VTSTicketingcargoAudit audit;

    public VTSCargoSeatMapRepository(VTSTicketingcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoSeatMap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoseatmap");
    }

    public VTSCargoSeatMap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoSeatMap> findByLayout(String value) { return rows.values().stream().filter(r -> r.layout().equals(value)).toList(); }

    public List<VTSCargoSeatMap> findByRowCountAtLeast(long min) { return rows.values().stream().filter(r -> r.rowCount() >= min).toList(); }

    public int size() { return rows.size(); }
}
