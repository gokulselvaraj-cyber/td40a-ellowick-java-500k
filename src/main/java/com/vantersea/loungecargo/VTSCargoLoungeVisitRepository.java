package com.vantersea.loungecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoLoungeVisit with the SQL it would run against vts_cargo_lounge_visit. */
public final class VTSCargoLoungeVisitRepository {
    static final String INSERT_CARGO_LOUNGE_VISIT = "INSERT INTO vts_cargo_lounge_visit (id, status, guest_count, paid, dwell_min) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, guest_count, paid, dwell_min FROM vts_cargo_lounge_visit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_lounge_visit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_lounge_visit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_lounge_visit WHERE id = ?";

    private final Map<String, VTSCargoLoungeVisit> rows = new LinkedHashMap<>();
    private final VTSLoungecargoAudit audit;

    public VTSCargoLoungeVisitRepository(VTSLoungecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoLoungeVisit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoloungevisit");
    }

    public VTSCargoLoungeVisit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoLoungeVisit> findByGuestCountAtLeast(long min) { return rows.values().stream().filter(r -> r.guestCount() >= min).toList(); }

    public List<VTSCargoLoungeVisit> findWithPaid() { return rows.values().stream().filter(r -> r.paid()).toList(); }

    public List<VTSCargoLoungeVisit> findByDwellMinAtLeast(long min) { return rows.values().stream().filter(r -> r.dwellMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
