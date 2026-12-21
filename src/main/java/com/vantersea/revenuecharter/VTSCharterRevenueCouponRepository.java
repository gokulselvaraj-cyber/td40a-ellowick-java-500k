package com.vantersea.revenuecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterRevenueCoupon with the SQL it would run against vts_charter_revenue_coupon. */
public final class VTSCharterRevenueCouponRepository {
    static final String INSERT_CHARTER_REVENUE_COUPON = "INSERT INTO vts_charter_revenue_coupon (id, status, prorated_amount, interline, miles) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, prorated_amount, interline, miles FROM vts_charter_revenue_coupon WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_revenue_coupon WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_revenue_coupon SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_revenue_coupon WHERE id = ?";

    private final Map<String, VTSCharterRevenueCoupon> rows = new LinkedHashMap<>();
    private final VTSRevenuecharterAudit audit;

    public VTSCharterRevenueCouponRepository(VTSRevenuecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterRevenueCoupon rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterrevenuecoupon");
    }

    public VTSCharterRevenueCoupon find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterRevenueCoupon> findByProratedAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.proratedAmount() >= min).toList(); }

    public List<VTSCharterRevenueCoupon> findWithInterline() { return rows.values().stream().filter(r -> r.interline()).toList(); }

    public List<VTSCharterRevenueCoupon> findByMilesAtLeast(long min) { return rows.values().stream().filter(r -> r.miles() >= min).toList(); }

    public int size() { return rows.size(); }
}
