package com.vantersea.loyaltycargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoFrequentFlyer with the SQL it would run against vts_cargo_frequent_flyer. */
public final class VTSCargoFrequentFlyerRepository {
    static final String INSERT_CARGO_FREQUENT_FLYER = "INSERT INTO vts_cargo_frequent_flyer (id, status, miles_balance, member_no) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, miles_balance, member_no FROM vts_cargo_frequent_flyer WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_frequent_flyer WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_frequent_flyer SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_frequent_flyer WHERE id = ?";

    private final Map<String, VTSCargoFrequentFlyer> rows = new LinkedHashMap<>();
    private final VTSLoyaltycargoAudit audit;

    public VTSCargoFrequentFlyerRepository(VTSLoyaltycargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoFrequentFlyer rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargofrequentflyer");
    }

    public VTSCargoFrequentFlyer find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoFrequentFlyer> findByMilesBalanceAtLeast(long min) { return rows.values().stream().filter(r -> r.milesBalance() >= min).toList(); }

    public List<VTSCargoFrequentFlyer> findByMemberNo(String value) { return rows.values().stream().filter(r -> r.memberNo().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
