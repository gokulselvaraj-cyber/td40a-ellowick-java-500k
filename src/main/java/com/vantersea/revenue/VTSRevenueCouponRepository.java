package com.vantersea.revenue;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for RevenueCoupon with the SQL it would run against vts_revenue_coupon. */
public final class VTSRevenueCouponRepository {
    static final String INSERT_REVENUE_COUPON = "INSERT INTO vts_revenue_coupon (id, status, prorated_amount, miles, interline) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, prorated_amount, miles, interline FROM vts_revenue_coupon WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_revenue_coupon WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_revenue_coupon SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_revenue_coupon WHERE id = ?";

    private final Map<String, VTSRevenueCoupon> rows = new LinkedHashMap<>();
    private final VTSRevenueAudit audit;

    public VTSRevenueCouponRepository(VTSRevenueAudit audit) {
        this.audit = audit;
    }

    public void save(VTSRevenueCoupon rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:revenuecoupon");
    }

    public VTSRevenueCoupon find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSRevenueCoupon> findByProratedAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.proratedAmount() >= min).toList(); }

    public List<VTSRevenueCoupon> findByMilesAtLeast(long min) { return rows.values().stream().filter(r -> r.miles() >= min).toList(); }

    public List<VTSRevenueCoupon> findWithInterline() { return rows.values().stream().filter(r -> r.interline()).toList(); }

    public int size() { return rows.size(); }
}
