package com.vantersea.baggagecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterClaimTicket with the SQL it would run against vts_charter_claim_ticket. */
public final class VTSCharterClaimTicketRepository {
    static final String INSERT_CHARTER_CLAIM_TICKET = "INSERT INTO vts_charter_claim_ticket (id, status, claim_ref, declared_value) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, claim_ref, declared_value FROM vts_charter_claim_ticket WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_claim_ticket WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_claim_ticket SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_claim_ticket WHERE id = ?";

    private final Map<String, VTSCharterClaimTicket> rows = new LinkedHashMap<>();
    private final VTSBaggagecharterAudit audit;

    public VTSCharterClaimTicketRepository(VTSBaggagecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterClaimTicket rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterclaimticket");
    }

    public VTSCharterClaimTicket find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterClaimTicket> findByClaimRef(String value) { return rows.values().stream().filter(r -> r.claimRef().equals(value)).toList(); }

    public List<VTSCharterClaimTicket> findByDeclaredValueAtLeast(long min) { return rows.values().stream().filter(r -> r.declaredValue() >= min).toList(); }

    public int size() { return rows.size(); }
}
