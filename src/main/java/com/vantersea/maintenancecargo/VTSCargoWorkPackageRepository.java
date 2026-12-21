package com.vantersea.maintenancecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoWorkPackage with the SQL it would run against vts_cargo_work_package. */
public final class VTSCargoWorkPackageRepository {
    static final String INSERT_CARGO_WORK_PACKAGE = "INSERT INTO vts_cargo_work_package (id, status, package_no, critical, man_hours) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, package_no, critical, man_hours FROM vts_cargo_work_package WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_work_package WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_work_package SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_work_package WHERE id = ?";

    private final Map<String, VTSCargoWorkPackage> rows = new LinkedHashMap<>();
    private final VTSMaintenancecargoAudit audit;

    public VTSCargoWorkPackageRepository(VTSMaintenancecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoWorkPackage rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoworkpackage");
    }

    public VTSCargoWorkPackage find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoWorkPackage> findByPackageNo(String value) { return rows.values().stream().filter(r -> r.packageNo().equals(value)).toList(); }

    public List<VTSCargoWorkPackage> findWithCritical() { return rows.values().stream().filter(r -> r.critical()).toList(); }

    public List<VTSCargoWorkPackage> findByManHoursBelow(double max) { return rows.values().stream().filter(r -> r.manHours() < max).toList(); }

    public int size() { return rows.size(); }
}
