package com.vantersea.loungecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterUnaccompaniedMinor with the SQL it would run against vts_charter_unaccompanied_minor. */
public final class VTSCharterUnaccompaniedMinorRepository {
    static final String INSERT_CHARTER_UNACCOMPANIED_MINOR = "INSERT INTO vts_charter_unaccompanied_minor (id, status, fee, age, guardian_pin) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, fee, age, guardian_pin FROM vts_charter_unaccompanied_minor WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_unaccompanied_minor WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_unaccompanied_minor SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_unaccompanied_minor WHERE id = ?";

    private final Map<String, VTSCharterUnaccompaniedMinor> rows = new LinkedHashMap<>();
    private final VTSLoungecharterAudit audit;

    public VTSCharterUnaccompaniedMinorRepository(VTSLoungecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterUnaccompaniedMinor rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterunaccompaniedminor");
    }

    public VTSCharterUnaccompaniedMinor find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterUnaccompaniedMinor> findByFeeAtLeast(long min) { return rows.values().stream().filter(r -> r.fee() >= min).toList(); }

    public List<VTSCharterUnaccompaniedMinor> findByAgeAtLeast(long min) { return rows.values().stream().filter(r -> r.age() >= min).toList(); }

    public List<VTSCharterUnaccompaniedMinor> findByGuardianPin(String value) { return rows.values().stream().filter(r -> r.guardianPin().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
