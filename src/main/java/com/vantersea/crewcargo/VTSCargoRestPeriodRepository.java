package com.vantersea.crewcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoRestPeriod with the SQL it would run against vts_cargo_rest_period. */
public final class VTSCargoRestPeriodRepository {
    static final String INSERT_CARGO_REST_PERIOD = "INSERT INTO vts_cargo_rest_period (id, status, rest_min, home_base, minimum_rest_min) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, rest_min, home_base, minimum_rest_min FROM vts_cargo_rest_period WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_rest_period WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_rest_period SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_rest_period WHERE id = ?";

    private final Map<String, VTSCargoRestPeriod> rows = new LinkedHashMap<>();
    private final VTSCrewcargoAudit audit;

    public VTSCargoRestPeriodRepository(VTSCrewcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoRestPeriod rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargorestperiod");
    }

    public VTSCargoRestPeriod find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoRestPeriod> findByRestMinAtLeast(long min) { return rows.values().stream().filter(r -> r.restMin() >= min).toList(); }

    public List<VTSCargoRestPeriod> findByHomeBase(String value) { return rows.values().stream().filter(r -> r.homeBase().equals(value)).toList(); }

    public List<VTSCargoRestPeriod> findByMinimumRestMinAtLeast(long min) { return rows.values().stream().filter(r -> r.minimumRestMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
