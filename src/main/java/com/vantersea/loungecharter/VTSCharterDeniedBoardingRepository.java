package com.vantersea.loungecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterDeniedBoarding with the SQL it would run against vts_charter_denied_boarding. */
public final class VTSCharterDeniedBoardingRepository {
    static final String INSERT_CHARTER_DENIED_BOARDING = "INSERT INTO vts_charter_denied_boarding (id, status, oversold, offer_amount) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, oversold, offer_amount FROM vts_charter_denied_boarding WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_denied_boarding WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_denied_boarding SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_denied_boarding WHERE id = ?";

    private final Map<String, VTSCharterDeniedBoarding> rows = new LinkedHashMap<>();
    private final VTSLoungecharterAudit audit;

    public VTSCharterDeniedBoardingRepository(VTSLoungecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterDeniedBoarding rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterdeniedboarding");
    }

    public VTSCharterDeniedBoarding find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterDeniedBoarding> findByOversoldAtLeast(long min) { return rows.values().stream().filter(r -> r.oversold() >= min).toList(); }

    public List<VTSCharterDeniedBoarding> findByOfferAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.offerAmount() >= min).toList(); }

    public int size() { return rows.size(); }
}
