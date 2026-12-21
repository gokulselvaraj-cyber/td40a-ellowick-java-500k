package com.vantersea.baggagecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoContainer with the SQL it would run against vts_cargo_container. */
public final class VTSCargoContainerRepository {
    static final String INSERT_CARGO_CONTAINER = "INSERT INTO vts_cargo_container (id, status, fill_percent, tare_kg, uld_code) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, fill_percent, tare_kg, uld_code FROM vts_cargo_container WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_container WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_container SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_container WHERE id = ?";

    private final Map<String, VTSCargoContainer> rows = new LinkedHashMap<>();
    private final VTSBaggagecargoAudit audit;

    public VTSCargoContainerRepository(VTSBaggagecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoContainer rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargocontainer");
    }

    public VTSCargoContainer find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoContainer> findByFillPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.fillPercent() >= min).toList(); }

    public List<VTSCargoContainer> findByTareKgAtLeast(long min) { return rows.values().stream().filter(r -> r.tareKg() >= min).toList(); }

    public List<VTSCargoContainer> findByUldCode(String value) { return rows.values().stream().filter(r -> r.uldCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
