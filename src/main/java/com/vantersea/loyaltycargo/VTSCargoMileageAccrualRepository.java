package com.vantersea.loyaltycargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoMileageAccrual with the SQL it would run against vts_cargo_mileage_accrual. */
public final class VTSCargoMileageAccrualRepository {
    static final String INSERT_CARGO_MILEAGE_ACCRUAL = "INSERT INTO vts_cargo_mileage_accrual (id, status, cabin, flown_miles) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, cabin, flown_miles FROM vts_cargo_mileage_accrual WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_mileage_accrual WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_mileage_accrual SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_mileage_accrual WHERE id = ?";

    private final Map<String, VTSCargoMileageAccrual> rows = new LinkedHashMap<>();
    private final VTSLoyaltycargoAudit audit;

    public VTSCargoMileageAccrualRepository(VTSLoyaltycargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoMileageAccrual rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargomileageaccrual");
    }

    public VTSCargoMileageAccrual find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoMileageAccrual> findByCabin(String value) { return rows.values().stream().filter(r -> r.cabin().equals(value)).toList(); }

    public List<VTSCargoMileageAccrual> findByFlownMilesAtLeast(long min) { return rows.values().stream().filter(r -> r.flownMiles() >= min).toList(); }

    public int size() { return rows.size(); }
}
