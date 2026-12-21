package com.vantersea.loungecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterMealVoucher with the SQL it would run against vts_charter_meal_voucher. */
public final class VTSCharterMealVoucherRepository {
    static final String INSERT_CHARTER_MEAL_VOUCHER = "INSERT INTO vts_charter_meal_voucher (id, status, issued_day, value) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, issued_day, value FROM vts_charter_meal_voucher WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_meal_voucher WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_meal_voucher SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_meal_voucher WHERE id = ?";

    private final Map<String, VTSCharterMealVoucher> rows = new LinkedHashMap<>();
    private final VTSLoungecharterAudit audit;

    public VTSCharterMealVoucherRepository(VTSLoungecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterMealVoucher rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartermealvoucher");
    }

    public VTSCharterMealVoucher find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterMealVoucher> findByIssuedDayAtLeast(long min) { return rows.values().stream().filter(r -> r.issuedDay() >= min).toList(); }

    public List<VTSCharterMealVoucher> findByValueAtLeast(long min) { return rows.values().stream().filter(r -> r.value() >= min).toList(); }

    public int size() { return rows.size(); }
}
