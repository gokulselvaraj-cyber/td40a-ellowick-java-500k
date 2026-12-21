package com.vantersea.crew;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CrewMember with the SQL it would run against vts_crew_member. */
public final class VTSCrewMemberRepository {
    static final String INSERT_CREW_MEMBER = "INSERT INTO vts_crew_member (id, status, employee_no, seniority, medical_expiry_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, employee_no, seniority, medical_expiry_day FROM vts_crew_member WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_crew_member WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_crew_member SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_crew_member WHERE id = ?";

    private final Map<String, VTSCrewMember> rows = new LinkedHashMap<>();
    private final VTSCrewAudit audit;

    public VTSCrewMemberRepository(VTSCrewAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCrewMember rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:crewmember");
    }

    public VTSCrewMember find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCrewMember> findByEmployeeNo(String value) { return rows.values().stream().filter(r -> r.employeeNo().equals(value)).toList(); }

    public List<VTSCrewMember> findBySeniorityAtLeast(long min) { return rows.values().stream().filter(r -> r.seniority() >= min).toList(); }

    public List<VTSCrewMember> findByMedicalExpiryDayAtLeast(long min) { return rows.values().stream().filter(r -> r.medicalExpiryDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
