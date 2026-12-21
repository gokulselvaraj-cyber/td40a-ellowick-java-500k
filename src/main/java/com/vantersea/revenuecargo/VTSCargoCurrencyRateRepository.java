package com.vantersea.revenuecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoCurrencyRate with the SQL it would run against vts_cargo_currency_rate. */
public final class VTSCargoCurrencyRateRepository {
    static final String INSERT_CARGO_CURRENCY_RATE = "INSERT INTO vts_cargo_currency_rate (id, status, effective_day, iso_code) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, effective_day, iso_code FROM vts_cargo_currency_rate WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_currency_rate WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_currency_rate SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_currency_rate WHERE id = ?";

    private final Map<String, VTSCargoCurrencyRate> rows = new LinkedHashMap<>();
    private final VTSRevenuecargoAudit audit;

    public VTSCargoCurrencyRateRepository(VTSRevenuecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoCurrencyRate rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargocurrencyrate");
    }

    public VTSCargoCurrencyRate find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoCurrencyRate> findByEffectiveDayAtLeast(long min) { return rows.values().stream().filter(r -> r.effectiveDay() >= min).toList(); }

    public List<VTSCargoCurrencyRate> findByIsoCode(String value) { return rows.values().stream().filter(r -> r.isoCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
