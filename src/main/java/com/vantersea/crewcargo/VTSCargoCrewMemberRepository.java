package com.vantersea.crewcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoCrewMember with the SQL it would run against vts_cargo_crew_member. */
public final class VTSCargoCrewMemberRepository {
    static final String INSERT_CARGO_CREW_MEMBER = "INSERT INTO vts_cargo_crew_member (id, status, employee_no, medical_expiry_day, seniority) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, employee_no, medical_expiry_day, seniority FROM vts_cargo_crew_member WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_crew_member WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_crew_member SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_crew_member WHERE id = ?";

    private final Map<String, VTSCargoCrewMember> rows = new LinkedHashMap<>();
    private final VTSCrewcargoAudit audit;

    public VTSCargoCrewMemberRepository(VTSCrewcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoCrewMember rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargocrewmember");
    }

    public VTSCargoCrewMember find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoCrewMember> findByEmployeeNo(String value) { return rows.values().stream().filter(r -> r.employeeNo().equals(value)).toList(); }

    public List<VTSCargoCrewMember> findByMedicalExpiryDayAtLeast(long min) { return rows.values().stream().filter(r -> r.medicalExpiryDay() >= min).toList(); }

    public List<VTSCargoCrewMember> findBySeniorityAtLeast(long min) { return rows.values().stream().filter(r -> r.seniority() >= min).toList(); }

    public int size() { return rows.size(); }
}
