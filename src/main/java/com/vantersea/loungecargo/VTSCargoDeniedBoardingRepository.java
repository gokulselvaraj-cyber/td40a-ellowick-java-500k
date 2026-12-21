package com.vantersea.loungecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoDeniedBoarding with the SQL it would run against vts_cargo_denied_boarding. */
public final class VTSCargoDeniedBoardingRepository {
    static final String INSERT_CARGO_DENIED_BOARDING = "INSERT INTO vts_cargo_denied_boarding (id, status, oversold, volunteers, offer_amount) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, oversold, volunteers, offer_amount FROM vts_cargo_denied_boarding WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_denied_boarding WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_denied_boarding SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_denied_boarding WHERE id = ?";

    private final Map<String, VTSCargoDeniedBoarding> rows = new LinkedHashMap<>();
    private final VTSLoungecargoAudit audit;

    public VTSCargoDeniedBoardingRepository(VTSLoungecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoDeniedBoarding rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargodeniedboarding");
    }

    public VTSCargoDeniedBoarding find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoDeniedBoarding> findByOversoldAtLeast(long min) { return rows.values().stream().filter(r -> r.oversold() >= min).toList(); }

    public List<VTSCargoDeniedBoarding> findByVolunteersAtLeast(long min) { return rows.values().stream().filter(r -> r.volunteers() >= min).toList(); }

    public List<VTSCargoDeniedBoarding> findByOfferAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.offerAmount() >= min).toList(); }

    public int size() { return rows.size(); }
}
