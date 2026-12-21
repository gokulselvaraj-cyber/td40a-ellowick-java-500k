package com.vantersea.loyaltycargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoAwardRedemption with the SQL it would run against vts_cargo_award_redemption. */
public final class VTSCargoAwardRedemptionRepository {
    static final String INSERT_CARGO_AWARD_REDEMPTION = "INSERT INTO vts_cargo_award_redemption (id, status, surcharge_fee, partner) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, surcharge_fee, partner FROM vts_cargo_award_redemption WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_award_redemption WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_award_redemption SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_award_redemption WHERE id = ?";

    private final Map<String, VTSCargoAwardRedemption> rows = new LinkedHashMap<>();
    private final VTSLoyaltycargoAudit audit;

    public VTSCargoAwardRedemptionRepository(VTSLoyaltycargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoAwardRedemption rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoawardredemption");
    }

    public VTSCargoAwardRedemption find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoAwardRedemption> findBySurchargeFeeAtLeast(long min) { return rows.values().stream().filter(r -> r.surchargeFee() >= min).toList(); }

    public List<VTSCargoAwardRedemption> findWithPartner() { return rows.values().stream().filter(r -> r.partner()).toList(); }

    public int size() { return rows.size(); }
}
