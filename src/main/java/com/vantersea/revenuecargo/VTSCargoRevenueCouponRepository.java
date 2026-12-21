package com.vantersea.revenuecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoRevenueCoupon with the SQL it would run against vts_cargo_revenue_coupon. */
public final class VTSCargoRevenueCouponRepository {
    static final String INSERT_CARGO_REVENUE_COUPON = "INSERT INTO vts_cargo_revenue_coupon (id, status, miles, interline, prorated_amount) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, miles, interline, prorated_amount FROM vts_cargo_revenue_coupon WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_revenue_coupon WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_revenue_coupon SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_revenue_coupon WHERE id = ?";

    private final Map<String, VTSCargoRevenueCoupon> rows = new LinkedHashMap<>();
    private final VTSRevenuecargoAudit audit;

    public VTSCargoRevenueCouponRepository(VTSRevenuecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoRevenueCoupon rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargorevenuecoupon");
    }

    public VTSCargoRevenueCoupon find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoRevenueCoupon> findByMilesAtLeast(long min) { return rows.values().stream().filter(r -> r.miles() >= min).toList(); }

    public List<VTSCargoRevenueCoupon> findWithInterline() { return rows.values().stream().filter(r -> r.interline()).toList(); }

    public List<VTSCargoRevenueCoupon> findByProratedAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.proratedAmount() >= min).toList(); }

    public int size() { return rows.size(); }
}
