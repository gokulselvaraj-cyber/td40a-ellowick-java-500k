package com.vantersea.loyaltycharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterFrequentFlyer with the SQL it would run against vts_charter_frequent_flyer. */
public final class VTSCharterFrequentFlyerRepository {
    static final String INSERT_CHARTER_FREQUENT_FLYER = "INSERT INTO vts_charter_frequent_flyer (id, status, member_no, miles_balance) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, member_no, miles_balance FROM vts_charter_frequent_flyer WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_frequent_flyer WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_frequent_flyer SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_frequent_flyer WHERE id = ?";

    private final Map<String, VTSCharterFrequentFlyer> rows = new LinkedHashMap<>();
    private final VTSLoyaltycharterAudit audit;

    public VTSCharterFrequentFlyerRepository(VTSLoyaltycharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterFrequentFlyer rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterfrequentflyer");
    }

    public VTSCharterFrequentFlyer find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterFrequentFlyer> findByMemberNo(String value) { return rows.values().stream().filter(r -> r.memberNo().equals(value)).toList(); }

    public List<VTSCharterFrequentFlyer> findByMilesBalanceAtLeast(long min) { return rows.values().stream().filter(r -> r.milesBalance() >= min).toList(); }

    public int size() { return rows.size(); }
}
