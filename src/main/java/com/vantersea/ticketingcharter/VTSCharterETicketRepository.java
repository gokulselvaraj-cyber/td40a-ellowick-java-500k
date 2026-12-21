package com.vantersea.ticketingcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterETicket with the SQL it would run against vts_charter_e_ticket. */
public final class VTSCharterETicketRepository {
    static final String INSERT_CHARTER_E_TICKET = "INSERT INTO vts_charter_e_ticket (id, status, ticket_no, coupon_count, refundable) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, ticket_no, coupon_count, refundable FROM vts_charter_e_ticket WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_e_ticket WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_e_ticket SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_e_ticket WHERE id = ?";

    private final Map<String, VTSCharterETicket> rows = new LinkedHashMap<>();
    private final VTSTicketingcharterAudit audit;

    public VTSCharterETicketRepository(VTSTicketingcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterETicket rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartereticket");
    }

    public VTSCharterETicket find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterETicket> findByTicketNo(String value) { return rows.values().stream().filter(r -> r.ticketNo().equals(value)).toList(); }

    public List<VTSCharterETicket> findByCouponCountAtLeast(long min) { return rows.values().stream().filter(r -> r.couponCount() >= min).toList(); }

    public List<VTSCharterETicket> findWithRefundable() { return rows.values().stream().filter(r -> r.refundable()).toList(); }

    public int size() { return rows.size(); }
}
