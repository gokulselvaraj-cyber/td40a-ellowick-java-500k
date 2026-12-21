package com.vantersea.loyaltycargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoMemberBenefit with the SQL it would run against vts_cargo_member_benefit. */
public final class VTSCargoMemberBenefitRepository {
    static final String INSERT_CARGO_MEMBER_BENEFIT = "INSERT INTO vts_cargo_member_benefit (id, status, benefit_code, expiry_day) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, benefit_code, expiry_day FROM vts_cargo_member_benefit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_member_benefit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_member_benefit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_member_benefit WHERE id = ?";

    private final Map<String, VTSCargoMemberBenefit> rows = new LinkedHashMap<>();
    private final VTSLoyaltycargoAudit audit;

    public VTSCargoMemberBenefitRepository(VTSLoyaltycargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoMemberBenefit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargomemberbenefit");
    }

    public VTSCargoMemberBenefit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoMemberBenefit> findByBenefitCode(String value) { return rows.values().stream().filter(r -> r.benefitCode().equals(value)).toList(); }

    public List<VTSCargoMemberBenefit> findByExpiryDayAtLeast(long min) { return rows.values().stream().filter(r -> r.expiryDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
