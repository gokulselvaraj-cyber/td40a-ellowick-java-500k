package com.vantersea.baggage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for ClaimTicket with the SQL it would run against vts_claim_ticket. */
public final class VTSClaimTicketRepository {
    static final String INSERT_CLAIM_TICKET = "INSERT INTO vts_claim_ticket (id, status, claim_ref, item_count, declared_value) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, claim_ref, item_count, declared_value FROM vts_claim_ticket WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_claim_ticket WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_claim_ticket SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_claim_ticket WHERE id = ?";

    private final Map<String, VTSClaimTicket> rows = new LinkedHashMap<>();
    private final VTSBaggageAudit audit;

    public VTSClaimTicketRepository(VTSBaggageAudit audit) {
        this.audit = audit;
    }

    public void save(VTSClaimTicket rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:claimticket");
    }

    public VTSClaimTicket find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSClaimTicket> findByClaimRef(String value) { return rows.values().stream().filter(r -> r.claimRef().equals(value)).toList(); }

    public List<VTSClaimTicket> findByItemCountAtLeast(long min) { return rows.values().stream().filter(r -> r.itemCount() >= min).toList(); }

    public List<VTSClaimTicket> findByDeclaredValueAtLeast(long min) { return rows.values().stream().filter(r -> r.declaredValue() >= min).toList(); }

    public int size() { return rows.size(); }
}
