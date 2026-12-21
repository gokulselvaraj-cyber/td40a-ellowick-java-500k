package com.vantersea.baggage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for BaggageItem with the SQL it would run against vts_baggage_item. */
public final class VTSBaggageItemRepository {
    static final String INSERT_BAGGAGE_ITEM = "INSERT INTO vts_baggage_item (id, status, tag_number, weight_kg, oversize) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, tag_number, weight_kg, oversize FROM vts_baggage_item WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_baggage_item WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_baggage_item SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_baggage_item WHERE id = ?";

    private final Map<String, VTSBaggageItem> rows = new LinkedHashMap<>();
    private final VTSBaggageAudit audit;

    public VTSBaggageItemRepository(VTSBaggageAudit audit) {
        this.audit = audit;
    }

    public void save(VTSBaggageItem rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:baggageitem");
    }

    public VTSBaggageItem find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSBaggageItem> findByTagNumber(String value) { return rows.values().stream().filter(r -> r.tagNumber().equals(value)).toList(); }

    public List<VTSBaggageItem> findByWeightKgBelow(double max) { return rows.values().stream().filter(r -> r.weightKg() < max).toList(); }

    public List<VTSBaggageItem> findWithOversize() { return rows.values().stream().filter(r -> r.oversize()).toList(); }

    public int size() { return rows.size(); }
}
