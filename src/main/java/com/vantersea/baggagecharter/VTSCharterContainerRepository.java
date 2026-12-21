package com.vantersea.baggagecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterContainer with the SQL it would run against vts_charter_container. */
public final class VTSCharterContainerRepository {
    static final String INSERT_CHARTER_CONTAINER = "INSERT INTO vts_charter_container (id, status, uld_code, tare_kg, fill_percent) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, uld_code, tare_kg, fill_percent FROM vts_charter_container WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_container WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_container SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_container WHERE id = ?";

    private final Map<String, VTSCharterContainer> rows = new LinkedHashMap<>();
    private final VTSBaggagecharterAudit audit;

    public VTSCharterContainerRepository(VTSBaggagecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterContainer rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercontainer");
    }

    public VTSCharterContainer find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterContainer> findByUldCode(String value) { return rows.values().stream().filter(r -> r.uldCode().equals(value)).toList(); }

    public List<VTSCharterContainer> findByTareKgAtLeast(long min) { return rows.values().stream().filter(r -> r.tareKg() >= min).toList(); }

    public List<VTSCharterContainer> findByFillPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.fillPercent() >= min).toList(); }

    public int size() { return rows.size(); }
}
