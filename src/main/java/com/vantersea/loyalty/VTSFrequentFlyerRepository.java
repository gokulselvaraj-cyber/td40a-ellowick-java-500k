package com.vantersea.loyalty;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for FrequentFlyer with the SQL it would run against vts_frequent_flyer. */
public final class VTSFrequentFlyerRepository {
    static final String INSERT_FREQUENT_FLYER = "INSERT INTO vts_frequent_flyer (id, status, member_no, miles_balance, tier_points) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, member_no, miles_balance, tier_points FROM vts_frequent_flyer WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_frequent_flyer WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_frequent_flyer SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_frequent_flyer WHERE id = ?";

    private final Map<String, VTSFrequentFlyer> rows = new LinkedHashMap<>();
    private final VTSLoyaltyAudit audit;

    public VTSFrequentFlyerRepository(VTSLoyaltyAudit audit) {
        this.audit = audit;
    }

    public void save(VTSFrequentFlyer rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:frequentflyer");
    }

    public VTSFrequentFlyer find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSFrequentFlyer> findByMemberNo(String value) { return rows.values().stream().filter(r -> r.memberNo().equals(value)).toList(); }

    public List<VTSFrequentFlyer> findByMilesBalanceAtLeast(long min) { return rows.values().stream().filter(r -> r.milesBalance() >= min).toList(); }

    public List<VTSFrequentFlyer> findByTierPointsAtLeast(long min) { return rows.values().stream().filter(r -> r.tierPoints() >= min).toList(); }

    public int size() { return rows.size(); }
}
