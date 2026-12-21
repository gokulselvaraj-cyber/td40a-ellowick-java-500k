package com.vantersea.revenuecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterCurrencyRate with the SQL it would run against vts_charter_currency_rate. */
public final class VTSCharterCurrencyRateRepository {
    static final String INSERT_CHARTER_CURRENCY_RATE = "INSERT INTO vts_charter_currency_rate (id, status, effective_day, iso_code, rate_value) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, effective_day, iso_code, rate_value FROM vts_charter_currency_rate WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_currency_rate WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_currency_rate SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_currency_rate WHERE id = ?";

    private final Map<String, VTSCharterCurrencyRate> rows = new LinkedHashMap<>();
    private final VTSRevenuecharterAudit audit;

    public VTSCharterCurrencyRateRepository(VTSRevenuecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterCurrencyRate rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercurrencyrate");
    }

    public VTSCharterCurrencyRate find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterCurrencyRate> findByEffectiveDayAtLeast(long min) { return rows.values().stream().filter(r -> r.effectiveDay() >= min).toList(); }

    public List<VTSCharterCurrencyRate> findByIsoCode(String value) { return rows.values().stream().filter(r -> r.isoCode().equals(value)).toList(); }

    public List<VTSCharterCurrencyRate> findByRateValueBelow(double max) { return rows.values().stream().filter(r -> r.rateValue() < max).toList(); }

    public int size() { return rows.size(); }
}
