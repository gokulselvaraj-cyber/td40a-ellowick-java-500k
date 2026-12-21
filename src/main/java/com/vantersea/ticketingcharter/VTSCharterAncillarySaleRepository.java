package com.vantersea.ticketingcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterAncillarySale with the SQL it would run against vts_charter_ancillary_sale. */
public final class VTSCharterAncillarySaleRepository {
    static final String INSERT_CHARTER_ANCILLARY_SALE = "INSERT INTO vts_charter_ancillary_sale (id, status, price, item_code) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, price, item_code FROM vts_charter_ancillary_sale WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_ancillary_sale WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_ancillary_sale SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_ancillary_sale WHERE id = ?";

    private final Map<String, VTSCharterAncillarySale> rows = new LinkedHashMap<>();
    private final VTSTicketingcharterAudit audit;

    public VTSCharterAncillarySaleRepository(VTSTicketingcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterAncillarySale rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterancillarysale");
    }

    public VTSCharterAncillarySale find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterAncillarySale> findByPriceAtLeast(long min) { return rows.values().stream().filter(r -> r.price() >= min).toList(); }

    public List<VTSCharterAncillarySale> findByItemCode(String value) { return rows.values().stream().filter(r -> r.itemCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
