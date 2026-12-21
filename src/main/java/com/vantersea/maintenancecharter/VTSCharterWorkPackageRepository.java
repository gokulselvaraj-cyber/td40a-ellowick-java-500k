package com.vantersea.maintenancecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterWorkPackage with the SQL it would run against vts_charter_work_package. */
public final class VTSCharterWorkPackageRepository {
    static final String INSERT_CHARTER_WORK_PACKAGE = "INSERT INTO vts_charter_work_package (id, status, man_hours, critical, package_no) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, man_hours, critical, package_no FROM vts_charter_work_package WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_work_package WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_work_package SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_work_package WHERE id = ?";

    private final Map<String, VTSCharterWorkPackage> rows = new LinkedHashMap<>();
    private final VTSMaintenancecharterAudit audit;

    public VTSCharterWorkPackageRepository(VTSMaintenancecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterWorkPackage rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterworkpackage");
    }

    public VTSCharterWorkPackage find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterWorkPackage> findByManHoursBelow(double max) { return rows.values().stream().filter(r -> r.manHours() < max).toList(); }

    public List<VTSCharterWorkPackage> findWithCritical() { return rows.values().stream().filter(r -> r.critical()).toList(); }

    public List<VTSCharterWorkPackage> findByPackageNo(String value) { return rows.values().stream().filter(r -> r.packageNo().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
