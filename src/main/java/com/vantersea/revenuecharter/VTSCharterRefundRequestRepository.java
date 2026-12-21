package com.vantersea.revenuecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterRefundRequest with the SQL it would run against vts_charter_refund_request. */
public final class VTSCharterRefundRequestRepository {
    static final String INSERT_CHARTER_REFUND_REQUEST = "INSERT INTO vts_charter_refund_request (id, status, days_since, refund_amount, penalty) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, days_since, refund_amount, penalty FROM vts_charter_refund_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_refund_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_refund_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_refund_request WHERE id = ?";

    private final Map<String, VTSCharterRefundRequest> rows = new LinkedHashMap<>();
    private final VTSRevenuecharterAudit audit;

    public VTSCharterRefundRequestRepository(VTSRevenuecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterRefundRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterrefundrequest");
    }

    public VTSCharterRefundRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterRefundRequest> findByDaysSinceAtLeast(long min) { return rows.values().stream().filter(r -> r.daysSince() >= min).toList(); }

    public List<VTSCharterRefundRequest> findByRefundAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.refundAmount() >= min).toList(); }

    public List<VTSCharterRefundRequest> findByPenaltyAtLeast(long min) { return rows.values().stream().filter(r -> r.penalty() >= min).toList(); }

    public int size() { return rows.size(); }
}
