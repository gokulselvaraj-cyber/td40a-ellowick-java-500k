package com.vantersea.ticketing;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for FareQuote with the SQL it would run against vts_fare_quote. */
public final class VTSFareQuoteRepository {
    static final String INSERT_FARE_QUOTE = "INSERT INTO vts_fare_quote (id, status, base_fare, tax_percent, advance_days) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, base_fare, tax_percent, advance_days FROM vts_fare_quote WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_fare_quote WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_fare_quote SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_fare_quote WHERE id = ?";

    private final Map<String, VTSFareQuote> rows = new LinkedHashMap<>();
    private final VTSTicketingAudit audit;

    public VTSFareQuoteRepository(VTSTicketingAudit audit) {
        this.audit = audit;
    }

    public void save(VTSFareQuote rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:farequote");
    }

    public VTSFareQuote find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSFareQuote> findByBaseFareAtLeast(long min) { return rows.values().stream().filter(r -> r.baseFare() >= min).toList(); }

    public List<VTSFareQuote> findByTaxPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.taxPercent() >= min).toList(); }

    public List<VTSFareQuote> findByAdvanceDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.advanceDays() >= min).toList(); }

    public int size() { return rows.size(); }
}
