package com.vantersea.maintenance;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for WorkPackage with the SQL it would run against vts_work_package. */
public final class VTSWorkPackageRepository {
    static final String INSERT_WORK_PACKAGE = "INSERT INTO vts_work_package (id, status, package_no, man_hours, critical) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, package_no, man_hours, critical FROM vts_work_package WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_work_package WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_work_package SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_work_package WHERE id = ?";

    private final Map<String, VTSWorkPackage> rows = new LinkedHashMap<>();
    private final VTSMaintenanceAudit audit;

    public VTSWorkPackageRepository(VTSMaintenanceAudit audit) {
        this.audit = audit;
    }

    public void save(VTSWorkPackage rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:workpackage");
    }

    public VTSWorkPackage find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSWorkPackage> findByPackageNo(String value) { return rows.values().stream().filter(r -> r.packageNo().equals(value)).toList(); }

    public List<VTSWorkPackage> findByManHoursBelow(double max) { return rows.values().stream().filter(r -> r.manHours() < max).toList(); }

    public List<VTSWorkPackage> findWithCritical() { return rows.values().stream().filter(r -> r.critical()).toList(); }

    public int size() { return rows.size(); }
}
