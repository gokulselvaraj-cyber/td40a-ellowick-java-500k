package com.vantersea.loyaltycargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoTierReview with the SQL it would run against vts_cargo_tier_review. */
public final class VTSCargoTierReviewRepository {
    static final String INSERT_CARGO_TIER_REVIEW = "INSERT INTO vts_cargo_tier_review (id, status, segments, qualifying_spend, review_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, segments, qualifying_spend, review_day FROM vts_cargo_tier_review WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_tier_review WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_tier_review SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_tier_review WHERE id = ?";

    private final Map<String, VTSCargoTierReview> rows = new LinkedHashMap<>();
    private final VTSLoyaltycargoAudit audit;

    public VTSCargoTierReviewRepository(VTSLoyaltycargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoTierReview rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargotierreview");
    }

    public VTSCargoTierReview find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoTierReview> findBySegmentsAtLeast(long min) { return rows.values().stream().filter(r -> r.segments() >= min).toList(); }

    public List<VTSCargoTierReview> findByQualifyingSpendAtLeast(long min) { return rows.values().stream().filter(r -> r.qualifyingSpend() >= min).toList(); }

    public List<VTSCargoTierReview> findByReviewDayAtLeast(long min) { return rows.values().stream().filter(r -> r.reviewDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
