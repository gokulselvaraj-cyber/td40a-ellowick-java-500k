package com.vantersea.baggagecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoClaimTicket with the SQL it would run against vts_cargo_claim_ticket. */
public final class VTSCargoClaimTicketRepository {
    static final String INSERT_CARGO_CLAIM_TICKET = "INSERT INTO vts_cargo_claim_ticket (id, status, declared_value, item_count, claim_ref) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, declared_value, item_count, claim_ref FROM vts_cargo_claim_ticket WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_claim_ticket WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_claim_ticket SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_claim_ticket WHERE id = ?";

    private final Map<String, VTSCargoClaimTicket> rows = new LinkedHashMap<>();
    private final VTSBaggagecargoAudit audit;

    public VTSCargoClaimTicketRepository(VTSBaggagecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoClaimTicket rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoclaimticket");
    }

    public VTSCargoClaimTicket find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoClaimTicket> findByDeclaredValueAtLeast(long min) { return rows.values().stream().filter(r -> r.declaredValue() >= min).toList(); }

    public List<VTSCargoClaimTicket> findByItemCountAtLeast(long min) { return rows.values().stream().filter(r -> r.itemCount() >= min).toList(); }

    public List<VTSCargoClaimTicket> findByClaimRef(String value) { return rows.values().stream().filter(r -> r.claimRef().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
