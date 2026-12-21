package com.vantersea.baggagecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterBaggageItem with the SQL it would run against vts_charter_baggage_item. */
public final class VTSCharterBaggageItemRepository {
    static final String INSERT_CHARTER_BAGGAGE_ITEM = "INSERT INTO vts_charter_baggage_item (id, status, weight_kg, tag_number, oversize) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, weight_kg, tag_number, oversize FROM vts_charter_baggage_item WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_baggage_item WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_baggage_item SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_baggage_item WHERE id = ?";

    private final Map<String, VTSCharterBaggageItem> rows = new LinkedHashMap<>();
    private final VTSBaggagecharterAudit audit;

    public VTSCharterBaggageItemRepository(VTSBaggagecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterBaggageItem rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterbaggageitem");
    }

    public VTSCharterBaggageItem find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterBaggageItem> findByWeightKgBelow(double max) { return rows.values().stream().filter(r -> r.weightKg() < max).toList(); }

    public List<VTSCharterBaggageItem> findByTagNumber(String value) { return rows.values().stream().filter(r -> r.tagNumber().equals(value)).toList(); }

    public List<VTSCharterBaggageItem> findWithOversize() { return rows.values().stream().filter(r -> r.oversize()).toList(); }

    public int size() { return rows.size(); }
}
