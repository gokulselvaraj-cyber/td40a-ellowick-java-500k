package com.vantersea.revenue;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CommissionStatement with the SQL it would run against vts_commission_statement. */
public final class VTSCommissionStatementRepository {
    static final String INSERT_COMMISSION_STATEMENT = "INSERT INTO vts_commission_statement (id, status, agency_code, rate_percent, sales) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, agency_code, rate_percent, sales FROM vts_commission_statement WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_commission_statement WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_commission_statement SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_commission_statement WHERE id = ?";

    private final Map<String, VTSCommissionStatement> rows = new LinkedHashMap<>();
    private final VTSRevenueAudit audit;

    public VTSCommissionStatementRepository(VTSRevenueAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCommissionStatement rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:commissionstatement");
    }

    public VTSCommissionStatement find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCommissionStatement> findByAgencyCode(String value) { return rows.values().stream().filter(r -> r.agencyCode().equals(value)).toList(); }

    public List<VTSCommissionStatement> findByRatePercentBelow(double max) { return rows.values().stream().filter(r -> r.ratePercent() < max).toList(); }

    public List<VTSCommissionStatement> findBySalesAtLeast(long min) { return rows.values().stream().filter(r -> r.sales() >= min).toList(); }

    public int size() { return rows.size(); }
}
