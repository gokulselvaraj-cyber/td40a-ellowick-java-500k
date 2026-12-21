package com.vantersea.lounge;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for LoungeVisit with the SQL it would run against vts_lounge_visit. */
public final class VTSLoungeVisitRepository {
    static final String INSERT_LOUNGE_VISIT = "INSERT INTO vts_lounge_visit (id, status, guest_count, dwell_min, paid) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, guest_count, dwell_min, paid FROM vts_lounge_visit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_lounge_visit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_lounge_visit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_lounge_visit WHERE id = ?";

    private final Map<String, VTSLoungeVisit> rows = new LinkedHashMap<>();
    private final VTSLoungeAudit audit;

    public VTSLoungeVisitRepository(VTSLoungeAudit audit) {
        this.audit = audit;
    }

    public void save(VTSLoungeVisit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:loungevisit");
    }

    public VTSLoungeVisit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSLoungeVisit> findByGuestCountAtLeast(long min) { return rows.values().stream().filter(r -> r.guestCount() >= min).toList(); }

    public List<VTSLoungeVisit> findByDwellMinAtLeast(long min) { return rows.values().stream().filter(r -> r.dwellMin() >= min).toList(); }

    public List<VTSLoungeVisit> findWithPaid() { return rows.values().stream().filter(r -> r.paid()).toList(); }

    public int size() { return rows.size(); }
}
