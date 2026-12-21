package com.vantersea.loungecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoMealVoucher with the SQL it would run against vts_cargo_meal_voucher. */
public final class VTSCargoMealVoucherRepository {
    static final String INSERT_CARGO_MEAL_VOUCHER = "INSERT INTO vts_cargo_meal_voucher (id, status, delay_band, issued_day, value) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, delay_band, issued_day, value FROM vts_cargo_meal_voucher WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_meal_voucher WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_meal_voucher SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_meal_voucher WHERE id = ?";

    private final Map<String, VTSCargoMealVoucher> rows = new LinkedHashMap<>();
    private final VTSLoungecargoAudit audit;

    public VTSCargoMealVoucherRepository(VTSLoungecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoMealVoucher rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargomealvoucher");
    }

    public VTSCargoMealVoucher find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoMealVoucher> findByDelayBandAtLeast(long min) { return rows.values().stream().filter(r -> r.delayBand() >= min).toList(); }

    public List<VTSCargoMealVoucher> findByIssuedDayAtLeast(long min) { return rows.values().stream().filter(r -> r.issuedDay() >= min).toList(); }

    public List<VTSCargoMealVoucher> findByValueAtLeast(long min) { return rows.values().stream().filter(r -> r.value() >= min).toList(); }

    public int size() { return rows.size(); }
}
