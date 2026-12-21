package com.vantersea.loyalty;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for AwardRedemption with the SQL it would run against vts_award_redemption. */
public final class VTSAwardRedemptionRepository {
    static final String INSERT_AWARD_REDEMPTION = "INSERT INTO vts_award_redemption (id, status, miles_spent, surcharge_fee, partner) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, miles_spent, surcharge_fee, partner FROM vts_award_redemption WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_award_redemption WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_award_redemption SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_award_redemption WHERE id = ?";

    private final Map<String, VTSAwardRedemption> rows = new LinkedHashMap<>();
    private final VTSLoyaltyAudit audit;

    public VTSAwardRedemptionRepository(VTSLoyaltyAudit audit) {
        this.audit = audit;
    }

    public void save(VTSAwardRedemption rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:awardredemption");
    }

    public VTSAwardRedemption find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSAwardRedemption> findByMilesSpentAtLeast(long min) { return rows.values().stream().filter(r -> r.milesSpent() >= min).toList(); }

    public List<VTSAwardRedemption> findBySurchargeFeeAtLeast(long min) { return rows.values().stream().filter(r -> r.surchargeFee() >= min).toList(); }

    public List<VTSAwardRedemption> findWithPartner() { return rows.values().stream().filter(r -> r.partner()).toList(); }

    public int size() { return rows.size(); }
}
