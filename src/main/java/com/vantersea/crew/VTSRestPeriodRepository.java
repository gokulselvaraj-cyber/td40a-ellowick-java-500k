package com.vantersea.crew;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for RestPeriod with the SQL it would run against vts_rest_period. */
public final class VTSRestPeriodRepository {
    static final String INSERT_REST_PERIOD = "INSERT INTO vts_rest_period (id, status, rest_min, minimum_rest_min, home_base) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, rest_min, minimum_rest_min, home_base FROM vts_rest_period WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_rest_period WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_rest_period SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_rest_period WHERE id = ?";

    private final Map<String, VTSRestPeriod> rows = new LinkedHashMap<>();
    private final VTSCrewAudit audit;

    public VTSRestPeriodRepository(VTSCrewAudit audit) {
        this.audit = audit;
    }

    public void save(VTSRestPeriod rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:restperiod");
    }

    public VTSRestPeriod find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSRestPeriod> findByRestMinAtLeast(long min) { return rows.values().stream().filter(r -> r.restMin() >= min).toList(); }

    public List<VTSRestPeriod> findByMinimumRestMinAtLeast(long min) { return rows.values().stream().filter(r -> r.minimumRestMin() >= min).toList(); }

    public List<VTSRestPeriod> findByHomeBase(String value) { return rows.values().stream().filter(r -> r.homeBase().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
