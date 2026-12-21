package com.vantersea.ticketingcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterFareQuote with the SQL it would run against vts_charter_fare_quote. */
public final class VTSCharterFareQuoteRepository {
    static final String INSERT_CHARTER_FARE_QUOTE = "INSERT INTO vts_charter_fare_quote (id, status, tax_percent, base_fare) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, tax_percent, base_fare FROM vts_charter_fare_quote WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_fare_quote WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_fare_quote SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_fare_quote WHERE id = ?";

    private final Map<String, VTSCharterFareQuote> rows = new LinkedHashMap<>();
    private final VTSTicketingcharterAudit audit;

    public VTSCharterFareQuoteRepository(VTSTicketingcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterFareQuote rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterfarequote");
    }

    public VTSCharterFareQuote find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterFareQuote> findByTaxPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.taxPercent() >= min).toList(); }

    public List<VTSCharterFareQuote> findByBaseFareAtLeast(long min) { return rows.values().stream().filter(r -> r.baseFare() >= min).toList(); }

    public int size() { return rows.size(); }
}
