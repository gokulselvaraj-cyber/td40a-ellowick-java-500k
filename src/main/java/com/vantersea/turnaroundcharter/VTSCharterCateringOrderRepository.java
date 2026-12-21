package com.vantersea.turnaroundcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterCateringOrder with the SQL it would run against vts_charter_catering_order. */
public final class VTSCharterCateringOrderRepository {
    static final String INSERT_CHARTER_CATERING_ORDER = "INSERT INTO vts_charter_catering_order (id, status, meal_count, trolleys, special_meals) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, meal_count, trolleys, special_meals FROM vts_charter_catering_order WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_catering_order WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_catering_order SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_catering_order WHERE id = ?";

    private final Map<String, VTSCharterCateringOrder> rows = new LinkedHashMap<>();
    private final VTSTurnaroundcharterAudit audit;

    public VTSCharterCateringOrderRepository(VTSTurnaroundcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterCateringOrder rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercateringorder");
    }

    public VTSCharterCateringOrder find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterCateringOrder> findByMealCountAtLeast(long min) { return rows.values().stream().filter(r -> r.mealCount() >= min).toList(); }

    public List<VTSCharterCateringOrder> findByTrolleysAtLeast(long min) { return rows.values().stream().filter(r -> r.trolleys() >= min).toList(); }

    public List<VTSCharterCateringOrder> findBySpecialMealsAtLeast(long min) { return rows.values().stream().filter(r -> r.specialMeals() >= min).toList(); }

    public int size() { return rows.size(); }
}
