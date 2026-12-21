package com.vantersea.ticketing;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for ETicket with the SQL it would run against vts_e_ticket. */
public final class VTSETicketRepository {
    static final String INSERT_E_TICKET = "INSERT INTO vts_e_ticket (id, status, ticket_no, coupon_count, refundable) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, ticket_no, coupon_count, refundable FROM vts_e_ticket WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_e_ticket WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_e_ticket SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_e_ticket WHERE id = ?";

    private final Map<String, VTSETicket> rows = new LinkedHashMap<>();
    private final VTSTicketingAudit audit;

    public VTSETicketRepository(VTSTicketingAudit audit) {
        this.audit = audit;
    }

    public void save(VTSETicket rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:eticket");
    }

    public VTSETicket find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSETicket> findByTicketNo(String value) { return rows.values().stream().filter(r -> r.ticketNo().equals(value)).toList(); }

    public List<VTSETicket> findByCouponCountAtLeast(long min) { return rows.values().stream().filter(r -> r.couponCount() >= min).toList(); }

    public List<VTSETicket> findWithRefundable() { return rows.values().stream().filter(r -> r.refundable()).toList(); }

    public int size() { return rows.size(); }
}
