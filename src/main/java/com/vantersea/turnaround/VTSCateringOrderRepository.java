package com.vantersea.turnaround;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CateringOrder with the SQL it would run against vts_catering_order. */
public final class VTSCateringOrderRepository {
    static final String INSERT_CATERING_ORDER = "INSERT INTO vts_catering_order (id, status, meal_count, special_meals, trolleys) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, meal_count, special_meals, trolleys FROM vts_catering_order WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_catering_order WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_catering_order SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_catering_order WHERE id = ?";

    private final Map<String, VTSCateringOrder> rows = new LinkedHashMap<>();
    private final VTSTurnaroundAudit audit;

    public VTSCateringOrderRepository(VTSTurnaroundAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCateringOrder rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cateringorder");
    }

    public VTSCateringOrder find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCateringOrder> findByMealCountAtLeast(long min) { return rows.values().stream().filter(r -> r.mealCount() >= min).toList(); }

    public List<VTSCateringOrder> findBySpecialMealsAtLeast(long min) { return rows.values().stream().filter(r -> r.specialMeals() >= min).toList(); }

    public List<VTSCateringOrder> findByTrolleysAtLeast(long min) { return rows.values().stream().filter(r -> r.trolleys() >= min).toList(); }

    public int size() { return rows.size(); }
}
