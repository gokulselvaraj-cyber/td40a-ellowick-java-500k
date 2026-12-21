package com.vantersea.ticketing;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for AncillarySale with the SQL it would run against vts_ancillary_sale. */
public final class VTSAncillarySaleRepository {
    static final String INSERT_ANCILLARY_SALE = "INSERT INTO vts_ancillary_sale (id, status, item_code, price, quantity) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, item_code, price, quantity FROM vts_ancillary_sale WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_ancillary_sale WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_ancillary_sale SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_ancillary_sale WHERE id = ?";

    private final Map<String, VTSAncillarySale> rows = new LinkedHashMap<>();
    private final VTSTicketingAudit audit;

    public VTSAncillarySaleRepository(VTSTicketingAudit audit) {
        this.audit = audit;
    }

    public void save(VTSAncillarySale rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:ancillarysale");
    }

    public VTSAncillarySale find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSAncillarySale> findByItemCode(String value) { return rows.values().stream().filter(r -> r.itemCode().equals(value)).toList(); }

    public List<VTSAncillarySale> findByPriceAtLeast(long min) { return rows.values().stream().filter(r -> r.price() >= min).toList(); }

    public List<VTSAncillarySale> findByQuantityAtLeast(long min) { return rows.values().stream().filter(r -> r.quantity() >= min).toList(); }

    public int size() { return rows.size(); }
}
