package com.vantersea.revenuecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterCommissionStatement with the SQL it would run against vts_charter_commission_statement. */
public final class VTSCharterCommissionStatementRepository {
    static final String INSERT_CHARTER_COMMISSION_STATEMENT = "INSERT INTO vts_charter_commission_statement (id, status, sales, agency_code, rate_percent) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, sales, agency_code, rate_percent FROM vts_charter_commission_statement WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_commission_statement WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_commission_statement SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_commission_statement WHERE id = ?";

    private final Map<String, VTSCharterCommissionStatement> rows = new LinkedHashMap<>();
    private final VTSRevenuecharterAudit audit;

    public VTSCharterCommissionStatementRepository(VTSRevenuecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterCommissionStatement rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercommissionstatement");
    }

    public VTSCharterCommissionStatement find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterCommissionStatement> findBySalesAtLeast(long min) { return rows.values().stream().filter(r -> r.sales() >= min).toList(); }

    public List<VTSCharterCommissionStatement> findByAgencyCode(String value) { return rows.values().stream().filter(r -> r.agencyCode().equals(value)).toList(); }

    public List<VTSCharterCommissionStatement> findByRatePercentBelow(double max) { return rows.values().stream().filter(r -> r.ratePercent() < max).toList(); }

    public int size() { return rows.size(); }
}
