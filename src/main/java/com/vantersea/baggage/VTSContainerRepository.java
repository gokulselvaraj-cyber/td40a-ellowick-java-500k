package com.vantersea.baggage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for Container with the SQL it would run against vts_container. */
public final class VTSContainerRepository {
    static final String INSERT_CONTAINER = "INSERT INTO vts_container (id, status, uld_code, tare_kg, fill_percent) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, uld_code, tare_kg, fill_percent FROM vts_container WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_container WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_container SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_container WHERE id = ?";

    private final Map<String, VTSContainer> rows = new LinkedHashMap<>();
    private final VTSBaggageAudit audit;

    public VTSContainerRepository(VTSBaggageAudit audit) {
        this.audit = audit;
    }

    public void save(VTSContainer rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:container");
    }

    public VTSContainer find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSContainer> findByUldCode(String value) { return rows.values().stream().filter(r -> r.uldCode().equals(value)).toList(); }

    public List<VTSContainer> findByTareKgAtLeast(long min) { return rows.values().stream().filter(r -> r.tareKg() >= min).toList(); }

    public List<VTSContainer> findByFillPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.fillPercent() >= min).toList(); }

    public int size() { return rows.size(); }
}
