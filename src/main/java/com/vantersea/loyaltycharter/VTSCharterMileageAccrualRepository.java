package com.vantersea.loyaltycharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterMileageAccrual with the SQL it would run against vts_charter_mileage_accrual. */
public final class VTSCharterMileageAccrualRepository {
    static final String INSERT_CHARTER_MILEAGE_ACCRUAL = "INSERT INTO vts_charter_mileage_accrual (id, status, flown_miles, bonus_percent, cabin) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, flown_miles, bonus_percent, cabin FROM vts_charter_mileage_accrual WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_mileage_accrual WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_mileage_accrual SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_mileage_accrual WHERE id = ?";

    private final Map<String, VTSCharterMileageAccrual> rows = new LinkedHashMap<>();
    private final VTSLoyaltycharterAudit audit;

    public VTSCharterMileageAccrualRepository(VTSLoyaltycharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterMileageAccrual rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartermileageaccrual");
    }

    public VTSCharterMileageAccrual find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterMileageAccrual> findByFlownMilesAtLeast(long min) { return rows.values().stream().filter(r -> r.flownMiles() >= min).toList(); }

    public List<VTSCharterMileageAccrual> findByBonusPercentAtLeast(long min) { return rows.values().stream().filter(r -> r.bonusPercent() >= min).toList(); }

    public List<VTSCharterMileageAccrual> findByCabin(String value) { return rows.values().stream().filter(r -> r.cabin().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
