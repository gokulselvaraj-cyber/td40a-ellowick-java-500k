package com.vantersea.ticketingcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoETicket with the SQL it would run against vts_cargo_e_ticket. */
public final class VTSCargoETicketRepository {
    static final String INSERT_CARGO_E_TICKET = "INSERT INTO vts_cargo_e_ticket (id, status, refundable, ticket_no, coupon_count) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, refundable, ticket_no, coupon_count FROM vts_cargo_e_ticket WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_e_ticket WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_e_ticket SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_e_ticket WHERE id = ?";

    private final Map<String, VTSCargoETicket> rows = new LinkedHashMap<>();
    private final VTSTicketingcargoAudit audit;

    public VTSCargoETicketRepository(VTSTicketingcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoETicket rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoeticket");
    }

    public VTSCargoETicket find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoETicket> findWithRefundable() { return rows.values().stream().filter(r -> r.refundable()).toList(); }

    public List<VTSCargoETicket> findByTicketNo(String value) { return rows.values().stream().filter(r -> r.ticketNo().equals(value)).toList(); }

    public List<VTSCargoETicket> findByCouponCountAtLeast(long min) { return rows.values().stream().filter(r -> r.couponCount() >= min).toList(); }

    public int size() { return rows.size(); }
}
