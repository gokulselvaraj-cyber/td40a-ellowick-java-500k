package com.vantersea.loyaltycharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterTierReview with the SQL it would run against vts_charter_tier_review. */
public final class VTSCharterTierReviewRepository {
    static final String INSERT_CHARTER_TIER_REVIEW = "INSERT INTO vts_charter_tier_review (id, status, review_day, qualifying_spend) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, review_day, qualifying_spend FROM vts_charter_tier_review WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_tier_review WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_tier_review SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_tier_review WHERE id = ?";

    private final Map<String, VTSCharterTierReview> rows = new LinkedHashMap<>();
    private final VTSLoyaltycharterAudit audit;

    public VTSCharterTierReviewRepository(VTSLoyaltycharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterTierReview rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartertierreview");
    }

    public VTSCharterTierReview find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterTierReview> findByReviewDayAtLeast(long min) { return rows.values().stream().filter(r -> r.reviewDay() >= min).toList(); }

    public List<VTSCharterTierReview> findByQualifyingSpendAtLeast(long min) { return rows.values().stream().filter(r -> r.qualifyingSpend() >= min).toList(); }

    public int size() { return rows.size(); }
}
