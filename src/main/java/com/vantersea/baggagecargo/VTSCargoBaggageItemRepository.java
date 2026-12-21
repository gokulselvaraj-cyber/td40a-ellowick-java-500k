package com.vantersea.baggagecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoBaggageItem with the SQL it would run against vts_cargo_baggage_item. */
public final class VTSCargoBaggageItemRepository {
    static final String INSERT_CARGO_BAGGAGE_ITEM = "INSERT INTO vts_cargo_baggage_item (id, status, tag_number, weight_kg) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, tag_number, weight_kg FROM vts_cargo_baggage_item WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_baggage_item WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_baggage_item SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_baggage_item WHERE id = ?";

    private final Map<String, VTSCargoBaggageItem> rows = new LinkedHashMap<>();
    private final VTSBaggagecargoAudit audit;

    public VTSCargoBaggageItemRepository(VTSBaggagecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoBaggageItem rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargobaggageitem");
    }

    public VTSCargoBaggageItem find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoBaggageItem> findByTagNumber(String value) { return rows.values().stream().filter(r -> r.tagNumber().equals(value)).toList(); }

    public List<VTSCargoBaggageItem> findByWeightKgBelow(double max) { return rows.values().stream().filter(r -> r.weightKg() < max).toList(); }

    public int size() { return rows.size(); }
}
