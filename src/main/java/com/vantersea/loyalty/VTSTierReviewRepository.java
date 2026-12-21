package com.vantersea.loyalty;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for TierReview with the SQL it would run against vts_tier_review. */
public final class VTSTierReviewRepository {
    static final String INSERT_TIER_REVIEW = "INSERT INTO vts_tier_review (id, status, segments, qualifying_spend, review_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, segments, qualifying_spend, review_day FROM vts_tier_review WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_tier_review WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_tier_review SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_tier_review WHERE id = ?";

    private final Map<String, VTSTierReview> rows = new LinkedHashMap<>();
    private final VTSLoyaltyAudit audit;

    public VTSTierReviewRepository(VTSLoyaltyAudit audit) {
        this.audit = audit;
    }

    public void save(VTSTierReview rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:tierreview");
    }

    public VTSTierReview find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSTierReview> findBySegmentsAtLeast(long min) { return rows.values().stream().filter(r -> r.segments() >= min).toList(); }

    public List<VTSTierReview> findByQualifyingSpendAtLeast(long min) { return rows.values().stream().filter(r -> r.qualifyingSpend() >= min).toList(); }

    public List<VTSTierReview> findByReviewDayAtLeast(long min) { return rows.values().stream().filter(r -> r.reviewDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
