package com.vantersea.ticketingcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoFareQuote with the SQL it would run against vts_cargo_fare_quote. */
public final class VTSCargoFareQuoteRepository {
    static final String INSERT_CARGO_FARE_QUOTE = "INSERT INTO vts_cargo_fare_quote (id, status, tax_percent, base_fare) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, tax_percent, base_fare FROM vts_cargo_fare_quote WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_fare_quote WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_fare_quote SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_fare_quote WHERE id = ?";

    private final Map<String, VTSCargoFareQuote> rows = new LinkedHashMap<>();
    private final VTSTicketingcargoAudit audit;

    public VTSCargoFareQuoteRepository(VTSTicketingcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoFareQuote rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargofarequote");
    }

    public VTSCargoFareQuote find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoFareQuote> findByTaxPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.taxPercent() >= min).toList(); }

    public List<VTSCargoFareQuote> findByBaseFareAtLeast(long min) { return rows.values().stream().filter(r -> r.baseFare() >= min).toList(); }

    public int size() { return rows.size(); }
}
