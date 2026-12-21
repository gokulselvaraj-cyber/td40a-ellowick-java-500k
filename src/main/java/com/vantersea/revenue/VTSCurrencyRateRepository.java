package com.vantersea.revenue;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CurrencyRate with the SQL it would run against vts_currency_rate. */
public final class VTSCurrencyRateRepository {
    static final String INSERT_CURRENCY_RATE = "INSERT INTO vts_currency_rate (id, status, iso_code, rate_value, effective_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, iso_code, rate_value, effective_day FROM vts_currency_rate WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_currency_rate WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_currency_rate SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_currency_rate WHERE id = ?";

    private final Map<String, VTSCurrencyRate> rows = new LinkedHashMap<>();
    private final VTSRevenueAudit audit;

    public VTSCurrencyRateRepository(VTSRevenueAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCurrencyRate rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:currencyrate");
    }

    public VTSCurrencyRate find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCurrencyRate> findByIsoCode(String value) { return rows.values().stream().filter(r -> r.isoCode().equals(value)).toList(); }

    public List<VTSCurrencyRate> findByRateValueBelow(double max) { return rows.values().stream().filter(r -> r.rateValue() < max).toList(); }

    public List<VTSCurrencyRate> findByEffectiveDayAtLeast(long min) { return rows.values().stream().filter(r -> r.effectiveDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
