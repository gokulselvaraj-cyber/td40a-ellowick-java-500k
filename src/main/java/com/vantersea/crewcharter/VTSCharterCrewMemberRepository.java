package com.vantersea.crewcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterCrewMember with the SQL it would run against vts_charter_crew_member. */
public final class VTSCharterCrewMemberRepository {
    static final String INSERT_CHARTER_CREW_MEMBER = "INSERT INTO vts_charter_crew_member (id, status, employee_no, seniority, medical_expiry_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, employee_no, seniority, medical_expiry_day FROM vts_charter_crew_member WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_crew_member WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_crew_member SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_crew_member WHERE id = ?";

    private final Map<String, VTSCharterCrewMember> rows = new LinkedHashMap<>();
    private final VTSCrewcharterAudit audit;

    public VTSCharterCrewMemberRepository(VTSCrewcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterCrewMember rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercrewmember");
    }

    public VTSCharterCrewMember find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterCrewMember> findByEmployeeNo(String value) { return rows.values().stream().filter(r -> r.employeeNo().equals(value)).toList(); }

    public List<VTSCharterCrewMember> findBySeniorityAtLeast(long min) { return rows.values().stream().filter(r -> r.seniority() >= min).toList(); }

    public List<VTSCharterCrewMember> findByMedicalExpiryDayAtLeast(long min) { return rows.values().stream().filter(r -> r.medicalExpiryDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
