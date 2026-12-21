package com.vantersea.loyaltycharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterAwardRedemption with the SQL it would run against vts_charter_award_redemption. */
public final class VTSCharterAwardRedemptionRepository {
    static final String INSERT_CHARTER_AWARD_REDEMPTION = "INSERT INTO vts_charter_award_redemption (id, status, partner, miles_spent) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, partner, miles_spent FROM vts_charter_award_redemption WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_award_redemption WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_award_redemption SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_award_redemption WHERE id = ?";

    private final Map<String, VTSCharterAwardRedemption> rows = new LinkedHashMap<>();
    private final VTSLoyaltycharterAudit audit;

    public VTSCharterAwardRedemptionRepository(VTSLoyaltycharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterAwardRedemption rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterawardredemption");
    }

    public VTSCharterAwardRedemption find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterAwardRedemption> findWithPartner() { return rows.values().stream().filter(r -> r.partner()).toList(); }

    public List<VTSCharterAwardRedemption> findByMilesSpentAtLeast(long min) { return rows.values().stream().filter(r -> r.milesSpent() >= min).toList(); }

    public int size() { return rows.size(); }
}
