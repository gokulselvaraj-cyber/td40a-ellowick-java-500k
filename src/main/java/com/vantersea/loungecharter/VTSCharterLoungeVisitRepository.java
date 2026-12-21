package com.vantersea.loungecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterLoungeVisit with the SQL it would run against vts_charter_lounge_visit. */
public final class VTSCharterLoungeVisitRepository {
    static final String INSERT_CHARTER_LOUNGE_VISIT = "INSERT INTO vts_charter_lounge_visit (id, status, dwell_min, guest_count) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, dwell_min, guest_count FROM vts_charter_lounge_visit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_lounge_visit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_lounge_visit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_lounge_visit WHERE id = ?";

    private final Map<String, VTSCharterLoungeVisit> rows = new LinkedHashMap<>();
    private final VTSLoungecharterAudit audit;

    public VTSCharterLoungeVisitRepository(VTSLoungecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterLoungeVisit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterloungevisit");
    }

    public VTSCharterLoungeVisit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterLoungeVisit> findByDwellMinAtLeast(long min) { return rows.values().stream().filter(r -> r.dwellMin() >= min).toList(); }

    public List<VTSCharterLoungeVisit> findByGuestCountAtLeast(long min) { return rows.values().stream().filter(r -> r.guestCount() >= min).toList(); }

    public int size() { return rows.size(); }
}
