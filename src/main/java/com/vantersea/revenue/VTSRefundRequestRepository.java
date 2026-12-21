package com.vantersea.revenue;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for RefundRequest with the SQL it would run against vts_refund_request. */
public final class VTSRefundRequestRepository {
    static final String INSERT_REFUND_REQUEST = "INSERT INTO vts_refund_request (id, status, refund_amount, penalty, days_since) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, refund_amount, penalty, days_since FROM vts_refund_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_refund_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_refund_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_refund_request WHERE id = ?";

    private final Map<String, VTSRefundRequest> rows = new LinkedHashMap<>();
    private final VTSRevenueAudit audit;

    public VTSRefundRequestRepository(VTSRevenueAudit audit) {
        this.audit = audit;
    }

    public void save(VTSRefundRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:refundrequest");
    }

    public VTSRefundRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSRefundRequest> findByRefundAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.refundAmount() >= min).toList(); }

    public List<VTSRefundRequest> findByPenaltyAtLeast(long min) { return rows.values().stream().filter(r -> r.penalty() >= min).toList(); }

    public List<VTSRefundRequest> findByDaysSinceAtLeast(long min) { return rows.values().stream().filter(r -> r.daysSince() >= min).toList(); }

    public int size() { return rows.size(); }
}
