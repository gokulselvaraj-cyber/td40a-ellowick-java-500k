package com.vantersea.loungecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoUnaccompaniedMinor with the SQL it would run against vts_cargo_unaccompanied_minor. */
public final class VTSCargoUnaccompaniedMinorRepository {
    static final String INSERT_CARGO_UNACCOMPANIED_MINOR = "INSERT INTO vts_cargo_unaccompanied_minor (id, status, age, guardian_pin) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, age, guardian_pin FROM vts_cargo_unaccompanied_minor WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_unaccompanied_minor WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_unaccompanied_minor SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_unaccompanied_minor WHERE id = ?";

    private final Map<String, VTSCargoUnaccompaniedMinor> rows = new LinkedHashMap<>();
    private final VTSLoungecargoAudit audit;

    public VTSCargoUnaccompaniedMinorRepository(VTSLoungecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoUnaccompaniedMinor rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargounaccompaniedminor");
    }

    public VTSCargoUnaccompaniedMinor find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoUnaccompaniedMinor> findByAgeAtLeast(long min) { return rows.values().stream().filter(r -> r.age() >= min).toList(); }

    public List<VTSCargoUnaccompaniedMinor> findByGuardianPin(String value) { return rows.values().stream().filter(r -> r.guardianPin().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
