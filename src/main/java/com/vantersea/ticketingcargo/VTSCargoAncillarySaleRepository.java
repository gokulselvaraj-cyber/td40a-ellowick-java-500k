package com.vantersea.ticketingcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoAncillarySale with the SQL it would run against vts_cargo_ancillary_sale. */
public final class VTSCargoAncillarySaleRepository {
    static final String INSERT_CARGO_ANCILLARY_SALE = "INSERT INTO vts_cargo_ancillary_sale (id, status, price, item_code) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, price, item_code FROM vts_cargo_ancillary_sale WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_ancillary_sale WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_ancillary_sale SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_ancillary_sale WHERE id = ?";

    private final Map<String, VTSCargoAncillarySale> rows = new LinkedHashMap<>();
    private final VTSTicketingcargoAudit audit;

    public VTSCargoAncillarySaleRepository(VTSTicketingcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoAncillarySale rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoancillarysale");
    }

    public VTSCargoAncillarySale find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoAncillarySale> findByPriceAtLeast(long min) { return rows.values().stream().filter(r -> r.price() >= min).toList(); }

    public List<VTSCargoAncillarySale> findByItemCode(String value) { return rows.values().stream().filter(r -> r.itemCode().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
