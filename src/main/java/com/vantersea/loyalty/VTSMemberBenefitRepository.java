package com.vantersea.loyalty;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for MemberBenefit with the SQL it would run against vts_member_benefit. */
public final class VTSMemberBenefitRepository {
    static final String INSERT_MEMBER_BENEFIT = "INSERT INTO vts_member_benefit (id, status, benefit_code, uses_left, expiry_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, benefit_code, uses_left, expiry_day FROM vts_member_benefit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_member_benefit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_member_benefit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_member_benefit WHERE id = ?";

    private final Map<String, VTSMemberBenefit> rows = new LinkedHashMap<>();
    private final VTSLoyaltyAudit audit;

    public VTSMemberBenefitRepository(VTSLoyaltyAudit audit) {
        this.audit = audit;
    }

    public void save(VTSMemberBenefit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:memberbenefit");
    }

    public VTSMemberBenefit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSMemberBenefit> findByBenefitCode(String value) { return rows.values().stream().filter(r -> r.benefitCode().equals(value)).toList(); }

    public List<VTSMemberBenefit> findByUsesLeftAtLeast(long min) { return rows.values().stream().filter(r -> r.usesLeft() >= min).toList(); }

    public List<VTSMemberBenefit> findByExpiryDayAtLeast(long min) { return rows.values().stream().filter(r -> r.expiryDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
