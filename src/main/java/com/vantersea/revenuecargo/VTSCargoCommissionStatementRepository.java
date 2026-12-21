package com.vantersea.revenuecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoCommissionStatement with the SQL it would run against vts_cargo_commission_statement. */
public final class VTSCargoCommissionStatementRepository {
    static final String INSERT_CARGO_COMMISSION_STATEMENT = "INSERT INTO vts_cargo_commission_statement (id, status, rate_percent, agency_code) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, rate_percent, agency_code FROM vts_cargo_commission_statement WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_commission_statement WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_commission_statement SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_commission_statement WHERE id = ?";

    private final Map<String, VTSCargoCommissionStatement> rows = new LinkedHashMap<>();
    private final VTSRevenuecargoAudit audit;

    public VTSCargoCommissionStatementRepository(VTSRevenuecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoCommissionStatement rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargocommissionstatement");
    }

    public VTSCargoCommissionStatement find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoCommissionStatement> findByRatePercentBelow(double max) { return rows.values().stream().filter(r -> r.ratePercent() < max).toList(); }

    public List<VTSCargoCommissionStatement> findByAgencyCode(String value) { return rows.values().stream().filter(r -> r.agencyCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
