package com.vantersea.loyalty;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for PartnerCredit with the SQL it would run against vts_partner_credit. */
public final class VTSPartnerCreditRepository {
    static final String INSERT_PARTNER_CREDIT = "INSERT INTO vts_partner_credit (id, status, partner_code, credit_miles, fee_rate) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, partner_code, credit_miles, fee_rate FROM vts_partner_credit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_partner_credit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_partner_credit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_partner_credit WHERE id = ?";

    private final Map<String, VTSPartnerCredit> rows = new LinkedHashMap<>();
    private final VTSLoyaltyAudit audit;

    public VTSPartnerCreditRepository(VTSLoyaltyAudit audit) {
        this.audit = audit;
    }

    public void save(VTSPartnerCredit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:partnercredit");
    }

    public VTSPartnerCredit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSPartnerCredit> findByPartnerCode(String value) { return rows.values().stream().filter(r -> r.partnerCode().equals(value)).toList(); }

    public List<VTSPartnerCredit> findByCreditMilesAtLeast(long min) { return rows.values().stream().filter(r -> r.creditMiles() >= min).toList(); }

    public List<VTSPartnerCredit> findByFeeRateBelow(double max) { return rows.values().stream().filter(r -> r.feeRate() < max).toList(); }

    public int size() { return rows.size(); }
}
