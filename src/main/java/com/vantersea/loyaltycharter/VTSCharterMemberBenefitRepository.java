package com.vantersea.loyaltycharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterMemberBenefit with the SQL it would run against vts_charter_member_benefit. */
public final class VTSCharterMemberBenefitRepository {
    static final String INSERT_CHARTER_MEMBER_BENEFIT = "INSERT INTO vts_charter_member_benefit (id, status, expiry_day, benefit_code) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, expiry_day, benefit_code FROM vts_charter_member_benefit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_member_benefit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_member_benefit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_member_benefit WHERE id = ?";

    private final Map<String, VTSCharterMemberBenefit> rows = new LinkedHashMap<>();
    private final VTSLoyaltycharterAudit audit;

    public VTSCharterMemberBenefitRepository(VTSLoyaltycharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterMemberBenefit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartermemberbenefit");
    }

    public VTSCharterMemberBenefit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterMemberBenefit> findByExpiryDayAtLeast(long min) { return rows.values().stream().filter(r -> r.expiryDay() >= min).toList(); }

    public List<VTSCharterMemberBenefit> findByBenefitCode(String value) { return rows.values().stream().filter(r -> r.benefitCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
