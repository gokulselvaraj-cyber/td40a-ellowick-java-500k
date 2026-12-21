package com.vantersea.lounge;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for DeniedBoarding with the SQL it would run against vts_denied_boarding. */
public final class VTSDeniedBoardingRepository {
    static final String INSERT_DENIED_BOARDING = "INSERT INTO vts_denied_boarding (id, status, offer_amount, volunteers, oversold) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, offer_amount, volunteers, oversold FROM vts_denied_boarding WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_denied_boarding WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_denied_boarding SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_denied_boarding WHERE id = ?";

    private final Map<String, VTSDeniedBoarding> rows = new LinkedHashMap<>();
    private final VTSLoungeAudit audit;

    public VTSDeniedBoardingRepository(VTSLoungeAudit audit) {
        this.audit = audit;
    }

    public void save(VTSDeniedBoarding rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:deniedboarding");
    }

    public VTSDeniedBoarding find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSDeniedBoarding> findByOfferAmountAtLeast(long min) { return rows.values().stream().filter(r -> r.offerAmount() >= min).toList(); }

    public List<VTSDeniedBoarding> findByVolunteersAtLeast(long min) { return rows.values().stream().filter(r -> r.volunteers() >= min).toList(); }

    public List<VTSDeniedBoarding> findByOversoldAtLeast(long min) { return rows.values().stream().filter(r -> r.oversold() >= min).toList(); }

    public int size() { return rows.size(); }
}
