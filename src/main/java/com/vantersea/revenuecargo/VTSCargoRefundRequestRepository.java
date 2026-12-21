package com.vantersea.revenuecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoRefundRequest with the SQL it would run against vts_cargo_refund_request. */
public final class VTSCargoRefundRequestRepository {
    static final String INSERT_CARGO_REFUND_REQUEST = "INSERT INTO vts_cargo_refund_request (id, status, refund_amount, penalty) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, refund_amount, penalty FROM vts_cargo_refund_request WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_refund_request WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_refund_request SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_refund_request WHERE id = ?";

    private final Map<String, VTSCargoRefundRequest> rows = new LinkedHashMap<>();
    private final VTSRevenuecargoAudit audit;

    public VTSCargoRefundRequestRepository(VTSRevenuecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoRefundRequest rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargorefundrequest");
    }

    public VTSCargoRefundRequest find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoRefundRequest> findByRefundAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.refundAmount() >= min).toList(); }

    public List<VTSCargoRefundRequest> findByPenaltyAtLeast(long min) { return rows.values().stream().filter(r -> r.penalty() >= min).toList(); }

    public int size() { return rows.size(); }
}
