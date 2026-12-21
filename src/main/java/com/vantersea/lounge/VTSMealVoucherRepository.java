package com.vantersea.lounge;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for MealVoucher with the SQL it would run against vts_meal_voucher. */
public final class VTSMealVoucherRepository {
    static final String INSERT_MEAL_VOUCHER = "INSERT INTO vts_meal_voucher (id, status, value, delay_band, issued_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, value, delay_band, issued_day FROM vts_meal_voucher WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_meal_voucher WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_meal_voucher SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_meal_voucher WHERE id = ?";

    private final Map<String, VTSMealVoucher> rows = new LinkedHashMap<>();
    private final VTSLoungeAudit audit;

    public VTSMealVoucherRepository(VTSLoungeAudit audit) {
        this.audit = audit;
    }

    public void save(VTSMealVoucher rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:mealvoucher");
    }

    public VTSMealVoucher find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSMealVoucher> findByValueAtLeast(long min) { return rows.values().stream().filter(r -> r.value() >= min).toList(); }

    public List<VTSMealVoucher> findByDelayBandAtLeast(long min) { return rows.values().stream().filter(r -> r.delayBand() >= min).toList(); }

    public List<VTSMealVoucher> findByIssuedDayAtLeast(long min) { return rows.values().stream().filter(r -> r.issuedDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
