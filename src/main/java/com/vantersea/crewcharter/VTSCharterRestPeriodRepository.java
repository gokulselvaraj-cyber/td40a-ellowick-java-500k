package com.vantersea.crewcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterRestPeriod with the SQL it would run against vts_charter_rest_period. */
public final class VTSCharterRestPeriodRepository {
    static final String INSERT_CHARTER_REST_PERIOD = "INSERT INTO vts_charter_rest_period (id, status, minimum_rest_min, home_base, rest_min) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, minimum_rest_min, home_base, rest_min FROM vts_charter_rest_period WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_rest_period WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_rest_period SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_rest_period WHERE id = ?";

    private final Map<String, VTSCharterRestPeriod> rows = new LinkedHashMap<>();
    private final VTSCrewcharterAudit audit;

    public VTSCharterRestPeriodRepository(VTSCrewcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterRestPeriod rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterrestperiod");
    }

    public VTSCharterRestPeriod find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterRestPeriod> findByMinimumRestMinAtLeast(long min) { return rows.values().stream().filter(r -> r.minimumRestMin() >= min).toList(); }

    public List<VTSCharterRestPeriod> findByHomeBase(String value) { return rows.values().stream().filter(r -> r.homeBase().equals(value)).toList(); }

    public List<VTSCharterRestPeriod> findByRestMinAtLeast(long min) { return rows.values().stream().filter(r -> r.restMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
