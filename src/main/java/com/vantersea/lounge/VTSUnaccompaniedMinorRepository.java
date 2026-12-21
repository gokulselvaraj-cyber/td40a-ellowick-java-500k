package com.vantersea.lounge;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for UnaccompaniedMinor with the SQL it would run against vts_unaccompanied_minor. */
public final class VTSUnaccompaniedMinorRepository {
    static final String INSERT_UNACCOMPANIED_MINOR = "INSERT INTO vts_unaccompanied_minor (id, status, age, fee, guardian_pin) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, age, fee, guardian_pin FROM vts_unaccompanied_minor WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_unaccompanied_minor WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_unaccompanied_minor SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_unaccompanied_minor WHERE id = ?";

    private final Map<String, VTSUnaccompaniedMinor> rows = new LinkedHashMap<>();
    private final VTSLoungeAudit audit;

    public VTSUnaccompaniedMinorRepository(VTSLoungeAudit audit) {
        this.audit = audit;
    }

    public void save(VTSUnaccompaniedMinor rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:unaccompaniedminor");
    }

    public VTSUnaccompaniedMinor find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSUnaccompaniedMinor> findByAgeAtLeast(long min) { return rows.values().stream().filter(r -> r.age() >= min).toList(); }

    public List<VTSUnaccompaniedMinor> findByFeeAtLeast(long min) { return rows.values().stream().filter(r -> r.fee() >= min).toList(); }

    public List<VTSUnaccompaniedMinor> findByGuardianPin(String value) { return rows.values().stream().filter(r -> r.guardianPin().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
