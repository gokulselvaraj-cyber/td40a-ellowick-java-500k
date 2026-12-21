package com.vantersea.loyaltycargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoPartnerCredit with the SQL it would run against vts_cargo_partner_credit. */
public final class VTSCargoPartnerCreditRepository {
    static final String INSERT_CARGO_PARTNER_CREDIT = "INSERT INTO vts_cargo_partner_credit (id, status, credit_miles, partner_code) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, credit_miles, partner_code FROM vts_cargo_partner_credit WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_partner_credit WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_partner_credit SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_partner_credit WHERE id = ?";

    private final Map<String, VTSCargoPartnerCredit> rows = new LinkedHashMap<>();
    private final VTSLoyaltycargoAudit audit;

    public VTSCargoPartnerCreditRepository(VTSLoyaltycargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoPartnerCredit rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargopartnercredit");
    }

    public VTSCargoPartnerCredit find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoPartnerCredit> findByCreditMilesAtLeast(long min) { return rows.values().stream().filter(r -> r.creditMiles() >= min).toList(); }

    public List<VTSCargoPartnerCredit> findByPartnerCode(String value) { return rows.values().stream().filter(r -> r.partnerCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
