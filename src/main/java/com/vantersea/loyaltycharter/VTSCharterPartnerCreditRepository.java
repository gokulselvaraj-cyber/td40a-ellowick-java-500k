package com.vantersea.loyaltycharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterPartnerCredit with the SQL it would run against vts_charter_partner_credit. */
public final class VTSCharterPartnerCreditRepository {
    static final String INSERT_CHARTER_PARTNER_CREDIT = "INSERT INTO vts_charter_partner_credit (id, status, fee_rate, credit_miles, partner_code) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, fee_rate, credit_miles, partner_code FROM vts_charter_partner_credit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_partner_credit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_partner_credit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_partner_credit WHERE id = ?";

    private final Map<String, VTSCharterPartnerCredit> rows = new LinkedHashMap<>();
    private final VTSLoyaltycharterAudit audit;

    public VTSCharterPartnerCreditRepository(VTSLoyaltycharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterPartnerCredit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterpartnercredit");
    }

    public VTSCharterPartnerCredit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterPartnerCredit> findByFeeRateBelow(double max) { return rows.values().stream().filter(r -> r.feeRate() < max).toList(); }

    public List<VTSCharterPartnerCredit> findByCreditMilesAtLeast(long min) { return rows.values().stream().filter(r -> r.creditMiles() >= min).toList(); }

    public List<VTSCharterPartnerCredit> findByPartnerCode(String value) { return rows.values().stream().filter(r -> r.partnerCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
